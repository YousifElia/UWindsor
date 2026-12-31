
// Interface = a contract. If you say you implement it you MUST follow it.

public interface Loanable { // each implement has to be inside each "item" ex. Book, Dvd, excluding Magazine bc it can't be loanable
	void checkout(); //borrow
	void returnitem(); //return
}
