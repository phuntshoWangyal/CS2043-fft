package team12.fft.model;

import java.io.IOException;
import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import team12.fft.datastore.ObjectReader;
import team12.fft.datastore.ObjectWriter;

//Contributing authors: Hayden Lees and Ian Millican
public class CategoryWorker {
	private static ArrayList<Category> list = new ArrayList<Category>();
	private static boolean wasStarted = false;
	private static ObservableList<Category> observableCategoryList = FXCollections.observableArrayList(getList());
	
	//Contributing authors: Hayden Lees
	public static void readIn(ObjectReader<Category> reader) {
		if (wasStarted) {return;}
		try {
			while(true) {
				Category next = reader.getNext();
				list.add(next);
				observableCategoryList.add(next);
				Category.changeNextID(next.getID());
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
	//Contributing Author: Ian Millican
	public static ObservableList<Category> getObservableList() {
		return observableCategoryList;
	}
}
