package team12.fft.model;

import java.io.IOException;
import java.util.ArrayList;
import team12.fft.datastore.ObjectReader;
import team12.fft.datastore.ObjectWriter;

public class StoredTransactionWorker {
	private static ArrayList<StoredTransaction> list = new ArrayList<StoredTransaction>();
	private static boolean wasStarted = false;
	
	public static void readIn(ObjectReader<StoredTransaction> reader) {
		if (wasStarted) {return;}
		try {
			while(true) {
				list.add(reader.getNext());
				StoredTransaction.incrementNextID();
			}
		} catch (IOException e) { //expected
			wasStarted = true;
			return;
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	public static void writeOut(ObjectWriter<StoredTransaction> writer) {
		try {
			for (StoredTransaction t : list) {
				writer.writeThis(t);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static ArrayList<StoredTransaction> getList(int getFlags) {
		ArrayList<StoredTransaction> ret = new ArrayList<StoredTransaction>();
		switch (getFlags) {
		case 1: //StoredTransactions with Unassigned buyer
			for (StoredTransaction t : list) {
				if (t.hasBuyer()) {
					ret.add(t);
				}
			}
			return ret;
		case 2: //StoredTransactions with Unassigned category
			for (StoredTransaction t : list) {
				if (t.hasCategory()) {
					ret.add(t);
				}
			}
			return ret;
		default: //All
			return list; 
		}
	}
	
	public static void updateList() {
		//TO DO maybe? idk since we give pointers if we modify the object in the model it should change here
	}

}
