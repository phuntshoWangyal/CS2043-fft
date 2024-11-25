package main.java.team12.fft.model;

import java.io.IOException;
import java.util.ArrayList;
import main.java.team12.fft.datastore.ObjectReader;
import main.java.team12.fft.datastore.ObjectWriter;

//Contributing authors: Hayden Lees
public class BankTransactionWorker {
	private static ArrayList<BankTransaction> list = new ArrayList<BankTransaction>();
	private static boolean wasStarted = false;
	private static boolean upToDate = false;
	
	//Contributing authors: Hayden Lees
	public static void readIn(ObjectReader<BankTransaction> reader) {
		if (wasStarted) {return;}
		try {
			while(true) {
				list.add(reader.getNext());
				BankTransaction.incrementNextID();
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
	public static void writeOut(ObjectWriter<BankTransaction> writer) {
		try {
			for (BankTransaction t : list) {
				writer.writeThis(t);
			}
			upToDate = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	//Contributing authors: Hayden Lees
	public static ArrayList<BankTransaction> getList() {
		return list; 
	}
	
	//Contributing authors: Hayden Lees
	public static void addToList(BankTransaction newTransaction) {
		list.add(newTransaction);
		upToDate = false;
	}
	
	//Contributing authors: Hayden Lees
	public static boolean getStatus() {
		return upToDate;
	}

}
