package team12.fft.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;

//Contributing authors: Hayden Lees

public class Category implements Serializable{
	/**
	 * 
	 */
	private static final long serialVersionUID = -4508661802932697560L;
	private static HashMap<String, Integer> usedKeywords = new HashMap<String, Integer>();
	private static int nextID = 0;
	private int ID;
	private ArrayList<String> keywords;
	private String categoryTitle;
	
	//Contributing authors: Hayden Lees
	public Category(ArrayList<String> keywords, String categoryTitle) throws Exception {
		ID = nextID;
		nextID++;
		boolean hasDupe = false;
		String problemKey = "";
		for (String key : keywords) {
			hasDupe = usedKeywords.containsKey(key);
			if (hasDupe) {
				problemKey = key;
				break;
			}
			usedKeywords.put(key, ID);
		}
		if (hasDupe) {
			int problemID = usedKeywords.get(problemKey);
			String message = "";
			if (ID == problemID) {
				message = "Category ID %d: Duplicate keyword in keywords '%s'";
			} else {
				message = "Category ID %d: already contains keyword '%s'";
			}
			throw new Exception(String.format(message, problemID, problemKey));
		}
		this.keywords = keywords;
		this.categoryTitle = categoryTitle;
	}
	
	//Contributing authors: Hayden Lees
	public int getID() {
		return ID;
	}
	
	//Contributing authors: Hayden Lees
	public ArrayList<String> getKeywords() {
		return keywords;
	}
	
	public static HashMap<String, Integer> getAllKeywords() {
		return usedKeywords;
	}
	
	//Contributing authors: Hayden Lees
	public String getTitle() {
		return categoryTitle;
	}

	@Override
	public String toString() {
		return String.format("%s: %s", categoryTitle, keywords);
	}

	public static void incrementNextID() {
		nextID++;
	}
	
	public void setTitle(String newTitle) {
		categoryTitle = newTitle;
	}

	public static void changeNextID(int newID) {
		nextID = (newID > nextID) ? newID + 1: nextID;
	}
}
