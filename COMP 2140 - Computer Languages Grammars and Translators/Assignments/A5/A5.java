import java.io.*;

class A5 {
    static A5Scanner scanner;
    static int cur;
    
    // Bitmask-based token sets (O(1) bitwise checks, no array bounds/cache overhead)
    private static final long TYPE_MASK = mkMask(A5Sym.INT, A5Sym.REAL, A5Sym.STRING);
    private static final long STMT_FIRST_MASK = mkMask(A5Sym.BEGIN, A5Sym.ID, A5Sym.RETURN, 
                                                       A5Sym.IF, A5Sym.WRITE, A5Sym.READ, 
                                                       A5Sym.INT, A5Sym.REAL, A5Sym.STRING);
    private static final long EXPR_FIRST_MASK = mkMask(A5Sym.NUM, A5Sym.LPAREN, A5Sym.ID);
    
    // Precomputed masks for hot paths
    private static final long ADDOP_MASK = mkMask(A5Sym.PLUS, A5Sym.MINUS);
    private static final long MULOP_MASK = mkMask(A5Sym.MULT, A5Sym.DIV);
    private static final long RELOP_MASK = mkMask(A5Sym.EQEQ, A5Sym.NEQ);
    private static final long BOOL_MASK = mkMask(A5Sym.TRUE, A5Sym.FALSE);
    
    // Ultra-fast inline membership check: (mask & (1L << sym)) != 0
    static boolean in(long mask, int sym) {
        return (mask & (1L << sym)) != 0;
    }
    
    // Mask builder for static initialization
    private static long mkMask(int... syms) {
        long m = 0;
        for (int s : syms) m |= (1L << s);
        return m;
    }

    static void next() throws IOException {
        cur = scanner.yylex();
    }

    public static void main(String[] args) throws Exception {
        try (BufferedWriter bw = new BufferedWriter(new FileWriter("a5.output"))) {
            scanner = new A5Scanner(new FileInputStream("A5.tiny"));
            next();
            boolean legal = program() && cur == A5Sym.EOF;
            bw.write((legal) ? "legal" : "illegal");
        }
    }
    
    // Inline match to avoid method call overhead on hot path
    static boolean match(int expected) throws IOException {
        if (cur == expected) {
            next();
            return true;
        }
        return false;
    }

    /* =========================================================
       LL(1) RECURSIVE DESCENT PARSER (No Backtracking)
       ========================================================= */

    static boolean program() throws IOException {
        if (!methodDecl()) return false;
        while (in(TYPE_MASK, cur)) {
            if (!methodDecl()) return false;
        }
        return true;
    }

    static boolean methodDecl() throws IOException {
        if (!in(TYPE_MASK, cur)) return false;
        next(); 
        
        if (cur == A5Sym.MAIN) next();
        return match(A5Sym.ID)
            && match(A5Sym.LPAREN)
            && (!in(TYPE_MASK, cur) || formalParams())
            && match(A5Sym.RPAREN)
            && block();
    }

    static boolean formalParams() throws IOException {
        if (!in(TYPE_MASK, cur)) return false;
        next();
        if (!match(A5Sym.ID)) return false;
        
        while (cur == A5Sym.COMMA) {
            next();
            if (!in(TYPE_MASK, cur)) return false;
            next();
            if (!match(A5Sym.ID)) return false;
        }
        return true;
    }

    static boolean block() throws IOException {
        if (!match(A5Sym.BEGIN)) return false;
        while (in(STMT_FIRST_MASK, cur)) {
            if (!statement()) return false;
        }
        return match(A5Sym.END);
    }

    static boolean statement() throws IOException {
        int s = cur;
        switch (s) {
            case A5Sym.BEGIN: return block();
            case A5Sym.INT:
            case A5Sym.REAL:
            case A5Sym.STRING: return localVarDecl();
            case A5Sym.ID: return assignStmt();
            case A5Sym.RETURN: return returnStmt();
            case A5Sym.IF: return ifStmt();
            case A5Sym.WRITE: return writeStmt();
            case A5Sym.READ: return readStmt();
            default: return false;
        }
    }

    static boolean localVarDecl() throws IOException {
        next(); 
        if (!match(A5Sym.ID)) return false;
        
        if (cur == A5Sym.SEMI) {
            next();
            return true;
        } else if (cur == A5Sym.ASSIGN) {
            next();
            if (cur == A5Sym.QSTRING) next();
            else if (!expression()) return false;
            
            return match(A5Sym.SEMI);
        }
        return false;
    }

    static boolean assignStmt() throws IOException {
        next(); 
        if (!match(A5Sym.ASSIGN)) return false;
        
        if (cur == A5Sym.QSTRING) next();
        else if (!expression()) return false;
        
        return match(A5Sym.SEMI);
    }

    static boolean returnStmt() throws IOException {
        next(); 
        return expression() && match(A5Sym.SEMI);
    }

    static boolean ifStmt() throws IOException {
        next(); 
        if (!match(A5Sym.LPAREN)) return false;
        if (!boolExp()) return false;
        if (!match(A5Sym.RPAREN)) return false;
        if (!statement()) return false;
        
        if (cur == A5Sym.ELSE) {
            next();
            if (!statement()) return false;
        }
        return true;
    }

    static boolean writeStmt() throws IOException {
        next(); 
        if (!match(A5Sym.LPAREN)) return false;
        if (!expression()) return false;
        if (!match(A5Sym.COMMA)) return false;
        if (!match(A5Sym.QSTRING)) return false;
        if (!match(A5Sym.RPAREN)) return false;
        return match(A5Sym.SEMI);
    }

    static boolean readStmt() throws IOException {
        next(); 
        if (!match(A5Sym.LPAREN)) return false;
        if (!match(A5Sym.ID)) return false;
        if (!match(A5Sym.COMMA)) return false;
        if (!match(A5Sym.QSTRING)) return false;
        if (!match(A5Sym.RPAREN)) return false;
        return match(A5Sym.SEMI);
    }

    static boolean expression() throws IOException {
        if (!multiplicativeExpr()) return false;
        while (in(ADDOP_MASK, cur)) {
            next();
            if (!multiplicativeExpr()) return false;
        }
        return true;
    }

    static boolean multiplicativeExpr() throws IOException {
        if (!primaryExpr()) return false;
        while (in(MULOP_MASK, cur)) {
            next();
            if (!primaryExpr()) return false;
        }
        return true;
    }

    static boolean primaryExpr() throws IOException {
        int c = cur;
        if (c == A5Sym.NUM) {
            cur = scanner.yylex();
            return true;
        }
        if (c == A5Sym.LPAREN) {
            cur = scanner.yylex();
            return expression() && match(A5Sym.RPAREN);
        }
        if (c == A5Sym.ID) {
            cur = scanner.yylex();
            if (cur == A5Sym.LPAREN) {
                cur = scanner.yylex();
                if (in(EXPR_FIRST_MASK, cur) && !actualParams()) return false;
                return match(A5Sym.RPAREN);
            }
            return true;
        }
        return false;
    }

    static boolean actualParams() throws IOException {
        if (!expression()) return false;
        while (cur == A5Sym.COMMA) {
            next();
            if (!expression()) return false;
        }
        return true;
    }

    static boolean boolExp() throws IOException {
        if (in(BOOL_MASK, cur)) {
            cur = scanner.yylex();
            return true;
        }
        
        if (!expression()) return false;
        if (!in(RELOP_MASK, cur)) return false;
        cur = scanner.yylex();
        return expression();
    }
}
