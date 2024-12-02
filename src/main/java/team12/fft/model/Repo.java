package team12.fft.model;

import team12.fft.datastore.AbstractReader;

//Contributing authors: Hayden Lees

public abstract class Repo {
	protected AbstractReader reader;
	
	
	//Contributing authors: Hayden Lees
	public Repo(AbstractReader reader) {
		this.reader = reader;
	}
	
	//Contributing authors: Hayden Lees
	//maybe replace void with some other type?
	public abstract void load();
}
