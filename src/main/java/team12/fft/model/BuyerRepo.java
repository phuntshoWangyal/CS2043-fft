package main.java.team12.fft.model;

import java.util.ArrayList;
import team12.fft.datastore.AbstractReader;

//Contributing authors: Hayden Lees

public class BuyerRepo {
	private ArrayList<Buyer> list;
	private AbstractReader reader;
	
	//Contributing authors: Hayden Lees
	public BuyerRepo(AbstractReader reader) {
		this.reader = reader;
	}
	
	//Contributing authors: Hayden Lees
	public ArrayList<Buyer> getList() {
		return list;
	}

	//Contributing authors: Hayden Lees
	public void load() {
		if (!reader.open()) {
			return;
		}
		String current = reader.getNextLine();
		while (!reader.reachedEndOfFile()) {
			String name = current;
			Buyer newBuyer = new Buyer(name);
			list.add(newBuyer);
			current = reader.getNextLine();
		}
	}

}
