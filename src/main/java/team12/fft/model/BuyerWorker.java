package team12.fft.model;

import java.util.ArrayList;

import team12.fft.datastore.ObjectReader;
import team12.fft.datastore.ObjectWriter;

public class BuyerWorker {
	private static ArrayList<Buyer> list = new ArrayList<Buyer>();
	private static boolean wasStarted = false;
	
	public static void readIn(ObjectReader<Buyer> reader) {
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

	public static void writeOut(ObjectWriter<Buyer> writer) {
		try {
			for (Buyer t : list) {
				writer.writeThis(t);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static ArrayList<Buyer> getList() {
		return list;
	}
}
