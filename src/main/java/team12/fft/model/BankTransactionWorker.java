package team12.fft.model;

import java.util.ArrayList;
import team12.fft.datastore.ObjectReader;
import team12.fft.datastore.ObjectWriter;

public class BankTransactionWorker {
	private static ArrayList<BankTransaction> list = new ArrayList<BankTransaction>();
	private static boolean wasStarted = false;
	
	public static void readIn(ObjectReader<BankTransaction> reader) {
		if (wasStarted) {return;}
		try {
			while(reader.remainingQty() > 0) {
				list.add(reader.getNext());
			}
			wasStarted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void writeOut(ObjectWriter<BankTransaction> writer) {
		try {
			for (BankTransaction t : list) {
				writer.writeThis(t);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public ArrayList<BankTransaction> getList(int getFlags) {
		return list; 
	}
	
	public static void updateList() {
		//TO DO maybe? idk since we give pointers if we modify the object in the model it should change here
	}

}
