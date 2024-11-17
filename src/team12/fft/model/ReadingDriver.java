package team12.fft.model;

import team12.fft.datastore.ObjectReader;

public class ReadingDriver {
	public static void main(String[] args) {
		ObjectReader<Category> r;
		Category c1;
		Category c2;
		try {
			r = new ObjectReader<Category>("Category.obj");
			c1 = r.getNext();
			c2 = r.getNext();
		} catch (Exception e) {
			e.printStackTrace();
			return;
		}
		System.out.println(c1.getID());
		System.out.println(c2.getID());
	}
}
