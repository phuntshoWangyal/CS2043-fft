package main.java.team12.fft.model;

import java.util.ArrayList;
import main.java.team12.fft.datastore.AbstractReader;

//Contributing authors: Hayden Lees

public class CategoryRepo {
	private ArrayList<Category> list;
	private AbstractReader reader;
	
	//Contributing authors: Hayden Lees
	public CategoryRepo(AbstractReader reader) {
		this.reader = reader;
	}

	//Contributing authors: Hayden Lees
	public ArrayList<Category> getList() {
		return list;
	}
	
	//Contributing authors: Hayden Lees
	public void load() {
		if (!reader.open()) {
			return;
		}
		String current = reader.getNextLine();
		while (!reader.reachedEndOfFile()) {
			String title = "";
			ArrayList<String> keywords = new ArrayList<String>();
			if (current.contains("|")) {
				String[] parts = {};
				parts = current.split("|", 2);
				title = parts[0];
				parts = parts[1].split("|");
				for (String part : parts) {
					keywords.add(part);
				}
			} else {
				continue;
			}
			try {
				Category newCategory = new Category(keywords, title);
				list.add(newCategory);
			} catch (Exception e) {
				e.printStackTrace();
				continue;
			}
			current = reader.getNextLine();
		}
	}

}
