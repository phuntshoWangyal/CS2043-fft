package team12.fft.model;

import java.io.Serializable;
import java.time.format.DateTimeFormatter;
import java.util.Date;

//Contributing authors: Hayden Lees

public abstract class Transaction implements Comparable<Transaction>,Serializable {
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	protected static int nextID = 0;
	private final DateTimeFormatter formatter = DateTimeFormatter.ofPattern("MM/dd/yyyy");
	protected int ID;
	protected Date date;
	protected String desc;
	
	//Contributing authors: Hayden Lees
	public Transaction(String date, String desc) {
		ID = nextID;
		nextID++;
		this.date = (Date) formatter.parse(date);
		this.desc = desc;
	}
	
	//Contributing authors: Hayden Lees
	public int getID() {
		return ID;
	}
	
	//Contributing authors: Hayden Lees
	public Date getDate() {
		return date;
	}
	
	//Contributing authors: Hayden Lees
	public String getDescription() {
		return desc;
	}
	
	//Contributing authors: Hayden Lees
	//Figure out how to sort by properties
	@Override
	public int compareTo(Transaction other) {
		return 0;
		//TO DO LATER
	}
	
	public static void incrementNextID() {
		nextID++;
	}
	
	public static void changeNextID(int newID) {
		if (newID > nextID) {
			nextID = newID;
		}
	}
}
