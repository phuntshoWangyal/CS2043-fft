package main.java.team12.fft.model;

import main.java.team12.fft.datastore.AbstractReader;
import java.util.ArrayList;

//Contributing authors: Hayden Lees

public class BankTransactionRepo extends TransactionRepo {
	private ArrayList<BankTransaction> transactionList;
	
	//Contributing authors: Hayden Lees
	public BankTransactionRepo(AbstractReader reader) {
		super(reader);
		transactionList = new ArrayList<>(); 
	}
	
	//Should Load return the list or are we fine with this
	public ArrayList<BankTransaction> getList() {
		return transactionList;
	}
	
	//Contributing authors: Hayden Lees and Phuntsho Wangyal Galay
	@Override
	public void load() {
	    if (!reader.open()) {
	        System.out.println("Failed to open the reader.");
	        return;
	    }

	    String current = reader.getNextLine();
	    while (!reader.reachedEndOfFile() && current != null) {
	        System.out.println("Current line from CSV: " + current);

	        String date = "";
	        String desc = "";
	        Money credit = null;
	        Money debit = null;	
	        Money balance = null;
	        if (current.contains("|")) {
	            String[] parts = current.split("\\|");
	            if (parts.length == 5) {
	                date = parts[0].trim();
	                desc = parts[1].trim();
	                try {
	                    credit = parts[2].trim().isEmpty() ? null : new Money(parts[2].trim());
	                } catch (NumberFormatException e) {
	                    System.out.println("Invalid credit value: " + parts[2]);
	                }
	                try {
	                    debit = parts[3].trim().isEmpty() ? null : new Money(parts[3].trim());
	                } catch (NumberFormatException e) {
	                    System.out.println("Invalid debit value: " + parts[3]);
	                }
	                try {
	                    balance = new Money(parts[4].trim());
	                } catch (NumberFormatException e) {
	                    System.out.println("Invalid balance value: " + parts[4]);
	                }

	                if (balance != null) {
	                    BankTransaction newTransaction = new BankTransaction(date, desc, credit, debit, balance);
	                    transactionList.add(newTransaction);
	                    System.out.println("Loaded transaction: " + newTransaction);
	                } else {
	                    System.out.println("Skipping transaction due to invalid balance.");
	                }
	            } else {
	                System.out.println("Line does not have 5 parts: " + current);
	            }
	        } else {
	            System.out.println("Invalid format (missing '|'): " + current);
	        }
	        current = reader.getNextLine();
	    }

	    System.out.println("Total transactions loaded: " + transactionList.size());
	}


	
	

	
	
}