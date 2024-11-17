package team12.fft.model;

import java.util.ArrayList;
import team12.fft.datastore.AbstractReader;
import team12.fft.datastore.AbstractWriter;

public class StoredTransactionWorker {
	private static ArrayList<StoredTransaction> list;
	private static boolean wasStarted = false;
	
	public static void readIn(AbstractReader reader) {
		if (wasStarted) {return;} //if we have already read in a StoredTransaction file
		if (!reader.open()) {return;} //if reader fails to find their file (also opens the reader)
		String current = reader.getNextLine();
		while(!reader.reachedEndOfFile()) {
			
		}
		
		wasStarted = true;
		
	}

	public static void writeOut(AbstractWriter writer) {
		
	}
	
	public static void updateList() {
		
	}

}
