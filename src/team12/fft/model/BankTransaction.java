package team12.fft.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

//Contributing authors are Ian Millican and Phuntsho Wangyal Galay.
public class BankTransaction implements Comparable<BankTransaction> {
	
	private int transactionID;
	private LocalDate transactionDate;
	private String description;
	private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
	private Money debit;
	private Money credit;
	private Money balance;
	
	public BankTransaction(int transactionID, LocalDate transactionDate, String description, Money debit, Money credit, Money balance) {
		this.transactionID = transactionID;
		this.transactionDate = transactionDate;
		this.description = description;
		this.debit = debit;
		this.credit = credit;
		this.balance = balance;
	}
	public LocalDate getDate() {
		return transactionDate;
	}
	
	public String getDescription() {
		return description;
	}
	
	public int getID() {
		return transactionID;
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
	
	@Override 
	public int compareTo(BankTransaction other) {
		return this.transactionDate.compareTo(other.transactionDate);
	}
	
}
