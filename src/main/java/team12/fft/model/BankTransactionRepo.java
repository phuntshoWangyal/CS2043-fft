package team12.fft.model;

import team12.fft.datastore.AbstractReader;
import java.util.ArrayList;

//Contributing authors: Hayden Lees

public class BankTransactionRepo {
	private ArrayList<BankTransaction> transactionList;
	private AbstractReader reader;
	
	//Contributing authors: Hayden Lees
	public BankTransactionRepo(AbstractReader reader) {
		this.reader = reader;
	}
	
	//Should Load return the list or are we fine with this
	public ArrayList<BankTransaction> getList() {
		return transactionList;
	}
	
	//Contributing authors: Hayden Lees
	public void load() {
		if (!reader.open()) {
			return;
		}
		String current = reader.getNextLine();
		while (!reader.reachedEndOfFile()) {
			String date = "";
			String desc = "";
			Money credit = null;
			Money debit = null;
			Money balance = null;
			if (current.contains("|")) {
				String[] parts = {};
				parts = current.split("|");
				date = parts[0];
				desc = parts[1];
				credit = (parts[2] == "") ? null: new Money(parts[2]);
				debit = (parts[3] == "") ? null: new Money(parts[3]);
				balance = new Money(parts[4]);
			} else {
				continue; //Figure this out (may not be necessary for BankTransaction)
			}
			BankTransaction newTransaction = new BankTransaction(date, desc, credit, debit, balance);
			transactionList.add(newTransaction);
			current = reader.getNextLine();
		}
	}
	
	
}
