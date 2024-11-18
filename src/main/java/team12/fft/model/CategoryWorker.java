package team12.fft.model;

import java.util.ArrayList;

import team12.fft.datastore.ObjectReader;
import team12.fft.datastore.ObjectWriter;

public class CategoryWorker {
	private static ArrayList<Category> list = new ArrayList<Category>();
	private static boolean wasStarted = false;
	
	public static void readIn(ObjectReader<Category> reader) {
		if (wasStarted) {return;}
		try {
			while(reader.remainingQty() > 0) {
				list.add(reader.getNext());
				Category.incrementNextID();
			}
			wasStarted = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	public static void writeOut(ObjectWriter<Category> writer) {
		try {
			for (Category t : list) {
				writer.writeThis(t);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	public static ArrayList<Category> getList() {
		return list;
	}
}
