package team12.fft.view.builders;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Builder;
import team12.fft.model.Transaction;
import team12.fft.model.StoredTransactionWorker;

public class ViewTransactionsBuilder implements Builder<Region>{
	Stage stage;
	ListView<Transaction> transactions;
	public ViewTransactionsBuilder(Stage stage) {
		this.stage = stage;
	}

	@Override
	public Region build() {
		VBox result = new VBox(buttonRow());
		result.getChildren().add(transactions);
		return result;
	}
	
	private Node createButton(String label,int flag) {
		Button result = new Button(label);
		result.setOnAction(e->{
			transactions(flag);
		});
		return result;
	}
	
	private Node buttonRow() {
		HBox result = new HBox(createButton("All",0));
		result.getChildren().add(createButton("Repeating Transactions",5));
		result.getChildren().add(createButton("Transactions With No Assigned Buyer",1));
		result.getChildren().add(createButton("Transactions With No Assigned Category",2));
		result.getChildren().add(createButton("Assigned Transactions",3));
		result.getChildren().add(createButton("Return to Main Menu",4));
		return result;
	}
	private void transactions(int flag) {
		if(flag==0 || flag==1 || flag==2) { //Viewing all transactions or those with no buyer/category yet
			transactions = new ListView<Transaction>(FXCollections.observableArrayList(StoredTransactionWorker.getList(flag)));
		} else if(flag==3) { //Viewing transactions with an assigned buyer
			ObservableList<Transaction> list = FXCollections.observableArrayList(StoredTransactionWorker.getList(0));
			list.removeAll(StoredTransactionWorker.getList(1));
			transactions = new ListView<Transaction>(list);
		} else if(flag==4) {
			//This will return us to the main menu, I need to think on how to do this
		}
	}
}











