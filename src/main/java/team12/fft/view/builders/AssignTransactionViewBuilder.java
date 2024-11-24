package main.java.team12.fft.view.builders;

import main.java.team12.fft.model.Buyer;
import main.java.team12.fft.model.StoredTransaction;
import main.java.team12.fft.model.StoredTransactionWorker;

import java.util.ArrayList;
import java.util.HashMap;

import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.control.*;
import javafx.util.Builder;
import main.java.team12.fft.model.BuyerWorker;
import javafx.scene.control.ComboBox;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
//Contributing Author: Ian Millican
public class AssignTransactionViewBuilder implements Builder<Region>{
	private ComboBox<Buyer> buyers;
	private VBox transactionList;
	private Button assignButton;
	private HashMap<StoredTransaction,Label> transactionLabelMap = new HashMap<>();
	private ArrayList<StoredTransaction> toBeAssigned = new ArrayList<StoredTransaction>();
	
	public AssignTransactionViewBuilder() {
		ArrayList<Buyer> b = new ArrayList<Buyer>();
		for(int i=0; i<10; i++) {
			b.add(new Buyer("buyer"+i));
		}
		buyers = new ComboBox<Buyer>(FXCollections.observableArrayList(b));
		//buyers = new ComboBox<>(FXCollections.observableArrayList(BuyerWorker.getList()));
		assignButton = new Button("Assign");
		assignButton.setOnAction(e-> {
			if(buyers.getValue()!=null) {
				StoredTransactionWorker.assign(toBeAssigned,buyers.getValue());
				for(StoredTransaction t: toBeAssigned) {
					transactionList.getChildren().remove(transactionLabelMap.get(t));
					transactionLabelMap.remove(t);
				}
			}
		});
		transactionList = new VBox();
		transactionList.setPadding(new Insets(10));
	}

	@Override
	public Region build() {
		HBox topControl = new HBox(10,buyers,assignButton);
		VBox result = new VBox(title(),topControl,transactionList);
		return result;
	}
	
	private Node title() {
		Label result = new Label("Choose Transactions and Buyer");
		return result;
	}

	private void changeSelection(StoredTransaction t,Label l) {
        if (toBeAssigned.contains(t)) {
        	l.setStyle("-fx-border-color: black; -fx-background-color: white;"); // Unhighlight
            toBeAssigned.remove(t);
        } else {
            l.setStyle("-fx-border-color: black; -fx-background-color: lightgray;"); // Highlight
            toBeAssigned.add(t);
        }
	}
	//Returns label instead of Node but is only used in a local method
	//addTransaction(StoredTransaction t) that has void return type
	private Label transactionLabel(StoredTransaction t) {
		Label result = new Label(t.toString());
		result.setStyle("-fx-border-color: black; -fx-background-color: white;");
		result.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> changeSelection(t,result));
		return result;
	}
	
	public void addTransaction(StoredTransaction t) {
		Label newLabel = transactionLabel(t);
		transactionList.getChildren().add(newLabel);
		transactionLabelMap.put(t, newLabel);
	}
	
}
