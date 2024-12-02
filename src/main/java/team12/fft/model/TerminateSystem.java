package team12.fft.model;

import team12.fft.datastore.ObjectWriter;

public class TerminateSystem {
	public static void terminate() {
		try {
			ObjectWriter<Buyer> writer = new ObjectWriter<Buyer>("", "BuyerObjects");
			BuyerWorker.writeOut(writer);
			writer.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
//		try {
//			ObjectWriter<StoredTransaction> writer = new ObjectWriter<StoredTransaction>("", "StoredTransactionObjects");
//			StoredTransactionWorker.writeOut(writer);
//			writer.close();
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			ObjectWriter<BankTransaction> writer = new ObjectWriter<BankTransaction>("", "BuyerObjects");
//			BankTransactionWorker.writeOut(writer);
//			writer.close();
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
//		try {
//			ObjectWriter<Category> writer = new ObjectWriter<Category>("", "StoredTransactionObjects");
//			CategoryWorker.writeOut(writer);
//			writer.close();
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
	}
}
