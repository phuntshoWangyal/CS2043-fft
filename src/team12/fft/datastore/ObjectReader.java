package team12.fft.datastore;

import java.io.FileInputStream;
import java.io.IOException;
import java.io.ObjectInputStream;

public class ObjectReader<D> {
	private ObjectInputStream objIn;
	
	public ObjectReader(String filepath) throws Exception {
		FileInputStream fileIn = new FileInputStream(filepath);
		objIn = new ObjectInputStream(fileIn);
	}
	
	@SuppressWarnings("unchecked")
	public D getNext() throws Exception {
		return (D) objIn.readObject();
	}
	
	public void close() throws IOException {
		objIn.close();
	}
	
	public int remainingQty() throws IOException {
		return objIn.available();
	}
	
}
