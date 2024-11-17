package team12.fft.datastore;

import java.io.IOException;

//Contributing authors: Hayden Lees

public class BinaryReader extends AbstractReader{
	private static final String[] TYPES = {"bin"};
	
	//Contributing authors: Hayden Lees
	public BinaryReader(String filepath) throws IOException {
		super(filepath, TYPES);
	}

	//Contributing authors: Hayden Lees
	@Override
	public boolean open() {
		return false;
	}

	//Contributing authors: Hayden Lees
	@Override
	public boolean close() {
		return false;
	}

	//Contributing authors: Hayden Lees
	@Override
	public String getNextLine() {
		return null;
	}

}
