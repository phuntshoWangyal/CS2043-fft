package team12.fft.model;

import java.util.ArrayList;
import team12.fft.datastore.ObjectWriter;

public class WrittingDriver {
	public static void main(String[] args) {
		ArrayList<String> k1 = new ArrayList<String>();
		k1.add("Esso");
		k1.add("Shell");
		k1.add("Irving");
		k1.add("Circle K");
		ArrayList<String> k2 = new ArrayList<String>();
		k2.add("Sobeys");
		k2.add("SuperStore");
		k2.add("Lawtons");
		k2.add("Bulkbarn");
		Category c1;
		Category c2;
		ObjectWriter<Category> w;
		try {
			c1 = new Category(k1, "Gas");
			c2 = new Category(k2, "Grocery");
			w = new ObjectWriter<Category>("","Category");
			w.writeThis(c2);
			w.writeThis(c1);
			w.close();
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
	}
}
