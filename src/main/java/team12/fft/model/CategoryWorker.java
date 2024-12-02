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
				System.out.println(next);
				Category.incrementNextID();
			}
		} catch (IOException e) { //expected when the while reaches end of file
			wasStarted = true;
			System.out.println("Test");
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
//		ArrayList<String> key1 = new ArrayList<>();
//		key1.add("Key1");
//		key1.add("Key2");
//		key1.add("Key3");
//		key1.add("Key4");
//		ArrayList<String> key2 = new ArrayList<>();
//		key2.add("Key12");
//		key2.add("Key22");
//		key2.add("Key32");
//		key2.add("Key42");
//		try {
//			list.add(new Category(key1,"Cat1"));
//			list.add(new Category(key2,"Cat2"));
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		return list;
	}
	//Contributing Author: Ian Millican
	public static ObservableList<Category> getObservableList() {
		return observableCategoryList;
	}
}
