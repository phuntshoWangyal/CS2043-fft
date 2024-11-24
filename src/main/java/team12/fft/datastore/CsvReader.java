package main.java.team12.fft.datastore;

import java.io.IOException;

//Contributing authors: Hayden Lees

public class CsvReader extends TxtReader {
	private static final String[] TYPES = {"csv"};
	
	//Contributing authors: Hayden Lees
	public CsvReader(String filepath) throws IOException {
		super(filepath, TYPES);
	}

	//Contributing authors: Hayden Lees
	@Override
	public String getNextLine() {
		String s = super.getNextLine();
		return String.join("|", s.split(","));
	}
	
}
