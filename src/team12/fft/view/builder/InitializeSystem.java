package team12.fft.view.builder;

import java.util.ArrayList;

import team12.fft.datastore.*;
import team12.fft.model.*;

// contributing authors Ian Millican
public class InitializeSystem {
	
	public static void initialize() {
		try {
			ObjectReader<Buyer> buyerReader = new ObjectReader<Buyer>("BuyerObjects.obj");
			BuyerWorker.readIn(buyerReader);
			buyerReader.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			ObjectReader<StoredTransaction> storedTransactionReader = new ObjectReader<StoredTransaction>("StoredTransactionObjects.obj");
			StoredTransactionWorker.readIn(storedTransactionReader);
			storedTransactionReader.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			ObjectReader<BankTransaction> bankTransactionReader = new ObjectReader<BankTransaction>("BankTransactionObjects.obj");
			BankTransactionWorker.readIn(bankTransactionReader);
			bankTransactionReader.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			ObjectReader<Category> categoryReader = new ObjectReader<Category>("CategoryObjects.obj");
			CategoryWorker.readIn(categoryReader);
			categoryReader.close();
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}

