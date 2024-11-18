package team12.fft.datastore;

import java.io.IOException;

//Contributing authors: Hayden Lees

public abstract class AbstractWriter {
	private String filepath;
	protected boolean isOpen;
	
	//Contributing authors: Hayden Lees
	public AbstractWriter(String filepath) {
		this.filepath = filepath;
		isOpen = false;
	}
	
	//Contributing authors: Hayden Lees
	public abstract boolean open();
	
	//Contributing authors: Hayden Lees
	public abstract boolean close();
	
	//Contributing authors: Hayden Lees
	public String getFilePath() {
		return filepath;
	}
	
	//Contributing authors: Hayden Lees
	public boolean isOpen() {
		return isOpen;
	}
	
}
