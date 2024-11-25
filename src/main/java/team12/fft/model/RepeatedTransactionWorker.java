package team12.fft.model;

import java.io.IOException;
import java.util.ArrayList;

import team12.fft.datastore.ObjectReader;
import team12.fft.datastore.ObjectWriter;

//Contributing authors: Hayden Lees
public class RepeatedTransactionWorker {
	private static ArrayList<RepeatedTransaction> list = new ArrayList<RepeatedTransaction>();
	private static boolean wasStarted = false;
	private static boolean upToDate = false;
	
	//Contributing authors: Hayden Lees
	public static void readIn(ObjectReader<RepeatedTransaction> reader) {
		if (wasStarted) {return;}
		try {
			while(true) {
				RepeatedTransaction newRT = reader.getNext();
				list.add(newRT);
				Transaction.changeNextID(newRT.getID());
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
	public static void writeOut(ObjectWriter<RepeatedTransaction> writer) {
		try {
			for (RepeatedTransaction t : list) {
				writer.writeThis(t);
			}
			upToDate = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	//Contributing authors: Hayden Lees
	public static ArrayList<RepeatedTransaction> getList() {
		return list; 
	}
	
	//Contributing authors: Hayden Lees
	public static void addToList(RepeatedTransaction newTransaction) {
		list.add(newTransaction);
		upToDate = false;
	}
	
	//Contributing authors: Hayden Lees
	public static boolean getStatus() {
		return upToDate;
	}

}
