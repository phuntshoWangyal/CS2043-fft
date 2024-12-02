package team12.fft.model;

import java.io.IOException;
import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import team12.fft.datastore.ObjectReader;
import team12.fft.datastore.ObjectWriter;

//Contributing authors: Hayden Lees
public class BuyerWorker {
	private static ArrayList<Buyer> list = new ArrayList<Buyer>();
	private static boolean wasStarted = false;
	private static ObservableList<Buyer> observableBuyerList = FXCollections.observableArrayList();
	
	//Contributing authors: Hayden Lees
	public static void readIn(ObjectReader<Buyer> reader) {
		if (wasStarted) {return;}
		try {
			while(true) {
				Buyer next = reader.getNext();
				list.add(next);
				observableBuyerList.add(next);
				Buyer.changeNextID(next.getID());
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
//		for(int i=0; i<=20; i++) {
//			list.add(new Buyer("Buyer"+i));
//		}
		return list;
	}
	//Contributing Author: Ian Millican
	public static ObservableList<Buyer> getObservableList() {
        return observableBuyerList;
    }

	//Contributing Author: Ian Millican
	public static void addBuyer(Buyer b) {
		list.add(b);
		observableBuyerList.add(b);
	}
	//Contributing Author: Ian Millican
	public static void removeBuyer(Buyer b) {
		list.remove(b);
		observableBuyerList.remove(b);
	}
}
