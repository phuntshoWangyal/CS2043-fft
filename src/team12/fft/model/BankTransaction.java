package team12.fft.model;

//Contributing authors are Ian Millican and Phuntsho Wangyal Galay.
public class BankTransaction extends Transaction {
	
	private Money debit;
	private Money credit;
	private Money balance;
	
	public BankTransaction(String transactionDate, String description, String debit, String credit, String balance) {
		super(transactionDate, description);
		this.debit = new Money(debit);
		this.credit = new Money(credit);
		this.balance = new Money(balance);
	}
	
	public Money getDebit() {
		return debit;
	}
	public Money getCredit() {
		return credit;
	}
	public Money getBalance() {
		return balance;
	}
	
}
