package main.java.team12.fft.view.controllers;

import java.util.ArrayList;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.layout.Region;
import main.java.team12.fft.model.Buyer;
import main.java.team12.fft.model.BuyerWorker;
import main.java.team12.fft.model.Money;
import main.java.team12.fft.model.StoredTransaction;
import main.java.team12.fft.model.StoredTransactionWorker;
import main.java.team12.fft.view.builders.AssignTransactionViewBuilder;
// Contributing Author: Ian Millican
public class AssignTransactionController {
	private AssignTransactionViewBuilder builder;
	private ObservableList<Buyer> buyerList;
	
	public AssignTransactionController() {
		builder = new AssignTransactionViewBuilder();
		buyerList = FXCollections.observableArrayList();
		for(int i=0; i<10; i++) {
			buyerList.add(new Buyer("buyer"+i));
		}
        //buyerList = FXCollections.observableArrayList(BuyerWorker.getList());
        
		ArrayList<StoredTransaction> list = new ArrayList<>();//StoredTransactionWorker.getList(1);
		for (int i = 1; i <= 10; i++) {
            // Assuming Money is a class that takes a double (e.g., 100.0) as value
            Money transactionValue = new Money(String.format("%f",100.0 * i)); // Example: 100.0, 200.0, ...
            String transactionDesc = "Transaction " + i;  // Example: "Transaction 1", "Transaction 2", ...
            String transactionDate = "11/02/2024";  // Example: "2024-11-01", "2024-11-02", ...
            
            // Create the transaction and add to the list
            list.add(new StoredTransaction(transactionDate, transactionDesc, transactionValue));
        }
		for(StoredTransaction t: list) {
        	builder.addTransaction(t);
        }
	}
	
	public Region getView() {
		return builder.build();
	}
}
