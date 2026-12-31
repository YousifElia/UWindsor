import java.io.*;

public class A5Scanner {
    private BufferedReader reader;
    private int currentChar = -1;

    public A5Scanner(InputStream input) throws IOException {
        reader = new BufferedReader(new InputStreamReader(input), 1 << 16);
        readNextChar();
    }

    private void readNextChar() throws IOException {
        currentChar = reader.read();
    }

    private void skipWhitespace() throws IOException {
        while (currentChar >= 0 && Character.isWhitespace((char) currentChar)) {
            readNextChar();
        }
    }

    public int yylex() throws IOException {
        skipWhitespace();

        if (currentChar < 0) {
            return A5Sym.EOF;
        }

        // Handle quoted strings
        if (currentChar == '"' || currentChar == '\'') {
            int quote = currentChar;
            readNextChar();
            while (currentChar >= 0 && currentChar != quote) {
                readNextChar();
            }
            if (currentChar == quote) {
                readNextChar();
            }
            return A5Sym.QSTRING;
        }

        // Handle identifiers and keywords
        if (Character.isLetter((char) currentChar)) {
            StringBuilder sb = new StringBuilder();
            while (currentChar >= 0 && (Character.isLetterOrDigit((char) currentChar) || currentChar == '_')) {
                sb.append((char) currentChar);
                readNextChar();
            }
            String word = sb.toString();
            
            switch (word) {
                case "WRITE": return A5Sym.WRITE;
                case "READ": return A5Sym.READ;
                case "IF": return A5Sym.IF;
                case "ELSE": return A5Sym.ELSE;
                case "RETURN": return A5Sym.RETURN;
                case "BEGIN": return A5Sym.BEGIN;
                case "END": return A5Sym.END;
                case "MAIN":
                case "main": return A5Sym.MAIN;
                case "INT": return A5Sym.INT;
                case "REAL": return A5Sym.REAL;
                case "STRING": return A5Sym.STRING;
                case "TRUE": return A5Sym.TRUE;
                case "FALSE": return A5Sym.FALSE;
                default: return A5Sym.ID;
            }
        }

        // Handle numbers
        if (Character.isDigit((char) currentChar)) {
            while (currentChar >= 0 && Character.isDigit((char) currentChar)) {
                readNextChar();
            }
            if (currentChar == '.' && reader.ready()) {
                readNextChar();
                while (currentChar >= 0 && Character.isDigit((char) currentChar)) {
                    readNextChar();
                }
            }
            return A5Sym.NUM;
        }

        // Handle operators and punctuation
        char ch = (char) currentChar;
        readNextChar();

        switch (ch) {
            case '+': return A5Sym.PLUS;
            case '-': return A5Sym.MINUS;
            case '*': return A5Sym.MULT;
            case '/': return A5Sym.DIV;
            case '(': return A5Sym.LPAREN;
            case ')': return A5Sym.RPAREN;
            case ';': return A5Sym.SEMI;
            case ',': return A5Sym.COMMA;
            case '=':
                if (currentChar == '=') {
                    readNextChar();
                    return A5Sym.EQEQ;
                }
                return A5Sym.ASSIGN;
            case '!':
                if (currentChar == '=') {
                    readNextChar();
                    return A5Sym.NEQ;
                }
                return A5Sym.error;
            default:
                return A5Sym.error;
        }
    }
}
