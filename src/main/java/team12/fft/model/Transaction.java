package main.java.team12.fft.model;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
// Contributing Author, Ian Millican and Hayden Lees
public abstract class Transaction implements Comparable<Transaction>{
	
	private int transactionID;
	private static int nextID = 0;
	private LocalDate transactionDate;
	private String description;
	private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
	private Buyer buyer;
	
	public Transaction(String transactionDate2, String description2) {
		transactionID = nextID;
		nextID++;
		transactionDate = LocalDate.parse(transactionDate2,formatter);
		description = description2;
		buyer = null;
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
	@Override 
	public int compareTo(Transaction other) {
		return this.transactionDate.compareTo(other.transactionDate);
	}
	public void setBuyer(Buyer buyerIn) {buyer = buyerIn;}
	public Buyer getBuyer() {return buyer;}
	public static void incrementNextID() {
		nextID++;
	}
}
