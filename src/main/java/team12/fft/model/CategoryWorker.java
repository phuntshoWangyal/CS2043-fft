package main.java.team12.fft.model;

import java.io.IOException;
import java.util.ArrayList;

import main.java.team12.fft.datastore.ObjectReader;
import main.java.team12.fft.datastore.ObjectWriter;

//Contributing authors: Hayden Lees
public class CategoryWorker {
	private static ArrayList<Category> list = new ArrayList<Category>();
	private static boolean wasStarted = false;
	
	//Contributing authors: Hayden Lees
	public static void readIn(ObjectReader<Category> reader) {
		if (wasStarted) {return;}
		try {
			while(true) {
				list.add(reader.getNext());
				Category.incrementNextID();
			}
		} catch (IOException e) { //expected when the while reaches end of file
			wasStarted = true;
			return;
		} catch (ClassNotFoundException e) {
			e.printStackTrace();
		} 
	}

	//Contributing authors: Hayden Lees
	public static void writeOut(ObjectWriter<Category> writer) {
		try {
			for (Category t : list) {
				writer.writeThis(t);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
	
	//Contributing authors: Hayden Lees
	public static ArrayList<Category> getList() {
		return list;
	}
}
