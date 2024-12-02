package team12.fft.model;

import java.io.IOException;
import java.util.ArrayList;

import team12.fft.datastore.ObjectReader;
import team12.fft.datastore.ObjectWriter;

//Contributing authors: Hayden Lees

public class StoredTransactionWorker {
	private static ArrayList<StoredTransaction> list = new ArrayList<StoredTransaction>();
	private static boolean wasStarted = false;
	private static boolean upToDate = false;
	
	//Contributing authors: Hayden Lees
	public static void readIn(ObjectReader<StoredTransaction> reader) {
		if (wasStarted) {return;}
		try {
			while(true) {
				StoredTransaction newST = reader.getNext();
				list.add(newST);
				Transaction.changeNextID(newST.getID());
			}
		} catch (IOException e) { //expected
			wasStarted = true;
			upToDate = true;
			return;
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	//Contributing authors: Hayden Lees
	public static void writeOut(ObjectWriter<StoredTransaction> writer) {
		try {
			for (StoredTransaction t : list) {
				writer.writeThis(t);
			}
			upToDate = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	//Contributing authors: Hayden Lees
	public static ArrayList<StoredTransaction> getList(int getFlags) {
		ArrayList<StoredTransaction> ret = new ArrayList<StoredTransaction>();
		switch (getFlags) {
		case 1: //StoredTransactions with Unassigned buyer
			for (StoredTransaction t : list) {
				if (!t.hasBuyer()) {
					ret.add(t);
				}
			}
			return ret;
		case 2: //StoredTransactions with Unassigned category
			for (StoredTransaction t : list) {
				if (!t.hasCategory()) {
					ret.add(t);
				}
			}
			return ret;
		default: //All
			return list; 
		}
	}
	
	//Contributing authors: Hayden Lees
	public static void addToList(StoredTransaction newTransaction) {
		list.add(newTransaction);
		upToDate  = false;
	}
	
	public static void addToList(ArrayList<StoredTransaction> newTransactions) {
		for (StoredTransaction newT : newTransactions) {
			list.add(newT);			
		}
		upToDate  = false;
	}
	
	//Contributing authors: Hayden Lees
	public static boolean getStatus() {
		return upToDate;
	}
	
	//Contributing Author: Ian Millican
	public static void assign(ArrayList<StoredTransaction> listIn, Buyer b) {
		for(StoredTransaction t: listIn) {
			t.setBuyer(b);
		}
	}

}
