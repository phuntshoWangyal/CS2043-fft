package team12.fft.model;

import java.io.Serializable;

//Contributing authors: Hayden Lees

public class Buyer implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -901391651422943549L;
	private static int nextID = 0;
	private int ID;
	private String name;
	
	//Contributing authors: Hayden Lees
	public Buyer(String name) {
		ID = nextID;
		nextID++;
		this.name = name;
	}
	
	//Contributing authors: Hayden Lees
	public String getName() {
		return name;
	}
	
	//Contributing authors: Hayden Lees
	public int getID() {
		return ID;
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
