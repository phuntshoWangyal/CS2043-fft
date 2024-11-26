package team12.fft.model;

import java.io.Serializable;

//Contributing Author, Ian Millican and Hayden Lees

public class Buyer implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -901391651422943549L;
	private String name;
	private int buyerID;
	public static int nextID = 0;
	
	public Buyer(String name) {
		this.name = name;
		buyerID = nextID;
		nextID++;
	}
	
	public int getID() {
		return buyerID;
	}
	
	public String getName() {
		return name;
	}
	
	@Override
	public String toString() {
		return name;
	}
	
	public static void changeNextID(int newID) {
		nextID = (newID > nextID) ? newID: nextID;
	}
}
