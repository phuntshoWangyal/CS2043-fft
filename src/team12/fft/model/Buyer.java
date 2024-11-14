package team12.fft.model;

public class Buyer {
	
	private String name;
	private int buyerID;
	public static int nextID = 0;
	
	public Buyer(String name) {
		this.name = name;
		buyerID = nextID;
		nextID++;
	}
	public String getName() {return name;}
	@Override
	public String toString() {
		return String.format("Buyer: %s, ID: %d", name,buyerID);
	}
}
