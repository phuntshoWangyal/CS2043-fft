package main.java.team12.fft.datastore;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

//Contributing authors: Hayden Lees
public class ObjectReader<D> {
	private ObjectInputStream objIn;
	
	//Contributing authors: Hayden Lees
	public ObjectReader(String filepath) throws Exception {
		FileInputStream fileIn = new FileInputStream(filepath);
		objIn = new ObjectInputStream(fileIn);
	}
	
	//Contributing authors: Hayden Lees
	@SuppressWarnings("unchecked")
	public D getNext() throws ClassNotFoundException, IOException {
		return (D) objIn.readObject();
	}
	
	//Contributing authors: Hayden Lees
	public void close() throws IOException {
		objIn.close();
	}
}
