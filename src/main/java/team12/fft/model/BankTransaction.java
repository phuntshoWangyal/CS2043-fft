package main.java.team12.fft.model;

import java.io.Serializable;

//Contributing authors are Ian Millican and Phuntsho Wangyal Galay.
public class BankTransaction extends Transaction implements Serializable {
	
	private static final long serialVersionUID = -2353467435673145728L;
	private Money debit;
	private Money credit;
	private Money balance;
	
	public BankTransaction(String transactionDate, String description, Money credit2, Money debit2, Money balance2) {
		super(transactionDate, description);
		this.debit = credit2;
		this.credit = debit2;
		this.balance = balance2;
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