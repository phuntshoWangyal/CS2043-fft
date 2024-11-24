package main.java.team12.fft.model;

public class Buyer {
	
	private String name;
	private int buyerID;
	public static int nextID = 0;
	
	public Buyer(String name) {
		this.name = name;
		buyerID = nextID;
		nextID++;
	}
	public int getID() {return buyerID;}
	@Override
	public String toString() {
		return name;
	}
	public static void incrementNextID() {
		nextID++;
	}
}
