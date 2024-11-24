package main.java.team12.fft.datastore;

import java.io.IOException;

//Contributing authors: Hayden Lees

public abstract class AbstractReader {
	private String filepath;
	protected boolean isOpen;
	protected boolean endOfFileReached;
	
	//Contributing authors: Hayden Lees
	public AbstractReader(String filepath) {
		this.filepath = filepath;
		isOpen = false;
		endOfFileReached = false;
	}
	
	//Contributing authors: Hayden Lees
	public AbstractReader(String filepath, String[] types) throws IOException {
		boolean correctFileType = false;
		for (String type : types) {
			correctFileType = filepath.endsWith(type);
			if (correctFileType) {
				break;
			}
		}
		if (!correctFileType) {
			throw new IOException("AbstractReader: file type is not supported");
		}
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
	
	//Contributing authors: Hayden Lees
	public boolean reachedEndOfFile() {
		return endOfFileReached;
	}
	
	public abstract String getNextLine();
}
