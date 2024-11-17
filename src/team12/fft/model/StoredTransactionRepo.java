package team12.fft.model;

import java.util.ArrayList;
import team12.fft.datastore.AbstractReader;

//Contributing authors: Hayden Lees

public class StoredTransactionRepo extends TransactionRepo {
	private ArrayList<StoredTransaction> transactionList;
	
	//Contributing authors: Hayden Lees
	public StoredTransactionRepo(AbstractReader reader) {
		super(reader);
	}

	public ArrayList<StoredTransaction> getList() {
		return transactionList;
	}
	
	//Contributing authors: Hayden Lees
	@Override
	public void load() {
		if (!reader.open()) {
			return;
		}
		String current = reader.getNextLine();
		while (!reader.reachedEndOfFile()) {
			String[] parts = {};
			if (current.contains("|")) {
				parts = current.split("|");
			} else {
				continue;//Figure this out
			}
			String date = parts[0];
			String desc = parts[1];
			Money value = new Money(parts[2]);
			//For buyer and category I am just expecting their ID to be stored with the StoredTransaction
			//And That we must force the order of them in their file
			//I just thought of a potential issue with the ID's
			StoredTransaction newTransaction = new StoredTransaction(date, desc, value, null, null);
			transactionList.add(newTransaction);
			current = reader.getNextLine();
		}
	}
}
	
