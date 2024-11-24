package main.java.team12.fft.model;

import java.io.IOException;
import java.util.ArrayList;

import main.java.team12.fft.datastore.ObjectReader;
import main.java,team12.fft.datastore.ObjectWriter;

//Contributing authors: Hayden Lees
public class BuyerWorker {
	private static ArrayList<Buyer> list = new ArrayList<Buyer>();
	private static boolean wasStarted = false;
	
	//Contributing authors: Hayden Lees
	public static void readIn(ObjectReader<Buyer> reader) {
		if (wasStarted) {return;}
		try {
			while(true) {
				list.add(reader.getNext());
				Buyer.incrementNextID();
			}
		} catch (IOException e) {
			wasStarted = true;
			return;
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		}
	}

	//Contributing authors: Hayden Lees
	public static void writeOut(ObjectWriter<Buyer> writer) {
		try {
			for (Buyer t : list) {
				writer.writeThis(t);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	//Contributing authors: Hayden Lees
	public static ArrayList<Buyer> getList() {
		return list;
	}
}
