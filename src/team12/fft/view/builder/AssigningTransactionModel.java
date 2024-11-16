package team12.fft.view.builder;

import java.util.ArrayList;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;
import team12.fft.model.*;

// contributing authors Ian Millican
public class AssigningTransactionModel {
	
	private TransactionList transactionList;
    private StringProperty assigningTransactionProperty;
    private TransactionRepo transactionRepo;
	
    public AssigningTransactionModel(TransactionRepo transactionRepo) {
        this.transactionRepo = transactionRepo;
        this.transactionList = new TransactionList();
        this.assigningTransactionProperty = new SimpleStringProperty();
    }
    
    
}

