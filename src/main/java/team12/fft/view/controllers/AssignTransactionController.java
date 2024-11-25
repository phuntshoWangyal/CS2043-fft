package main.java.team12.fft.view.controllers;

import java.util.ArrayList;
import javafx.scene.layout.Region;
import main.java.team12.fft.model.StoredTransaction;
import main.java.team12.fft.model.StoredTransactionWorker;
import main.java.team12.fft.view.builders.AssignTransactionViewBuilder;
// Contributing Author: Ian Millican
public class AssignTransactionController {
	private AssignTransactionViewBuilder builder;
	
	public AssignTransactionController() {
		builder = new AssignTransactionViewBuilder();        
		ArrayList<StoredTransaction> list = StoredTransactionWorker.getList(1);
		for(StoredTransaction t: list) {
        	builder.addTransaction(t);
        }
	}
	
	public Region getView() {
		return builder.build();
	}
}
