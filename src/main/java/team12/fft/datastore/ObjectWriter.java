package main.java.team12.fft.datastore;

import java.io.FileOutputStream;
import java.io.ObjectOutputStream;

//Contributing authors: Hayden Lees
public class ObjectWriter<D extends Object> {
	private ObjectOutputStream objOut;
	
	//Contributing authors: Hayden Lees
	//outputFolder must end with \ for windows and the respective thing for each OS or ""
	//typeName should be same as D in the declaration.
	public ObjectWriter(String outputFolder, String typeName) throws Exception {
		String filepath = String.format("%s%s.obj", outputFolder, typeName);
		FileOutputStream fileOut = new FileOutputStream(filepath);
		objOut = new ObjectOutputStream(fileOut);
	}
	
	//Contributing authors: Hayden Lees
	public void writeThis(D obj) throws Exception {
		objOut.writeObject(obj);
	}
	
	//Contributing authors: Hayden Lees
	public void close() throws Exception {
		objOut.close();
	}
	
}
