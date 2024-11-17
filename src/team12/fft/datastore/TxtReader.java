package team12.fft.datastore;

import java.io.FileReader;
import java.io.IOException;

//Contributing authors: Hayden Lees

public class TxtReader extends AbstractReader {
	private FileReader reader;
	
	//Contributing authors: Hayden Lees
	public TxtReader(String filepath) {
		super(filepath);
	}

	//Contributing authors: Hayden Lees
	public TxtReader(String filepath, String[] types) throws IOException {
		super(filepath, types);
	}

	//Contributing authors: Hayden Lees
	@Override
	public boolean open() {
		try {
			reader = new FileReader(super.getFilePath());
			super.isOpen = true;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return super.isOpen();
	}

	//Contributing authors: Hayden Lees
	@Override
	public boolean close() {
		try {
			reader.close();
			super.isOpen = false;
		} catch (Exception e) {
			e.printStackTrace();
		}
		return !super.isOpen();
	}
	
	//Contributing authors: Hayden Lees
	public String getNextLine() {
		String toReturn = "";
		try {
			int current = reader.read();
			while (current != (int)'\n' && current != -1) {
				char c = (char) current;
				toReturn.concat(String.format("%s", c));
				current = reader.read();
			}
			if (current != -1) {
				super.endOfFileReached = true;
			}
		} catch (IOException e) {
			e.printStackTrace();
			return null;
		}
		return toReturn;
	}
}
