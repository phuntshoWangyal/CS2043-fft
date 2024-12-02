package team12.fft.view.builders;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Builder;
import team12.fft.model.Transaction;
import team12.fft.view.controllers.MainLayoutController;
import team12.fft.model.StoredTransactionWorker;
//Contributing Author: Ian Millican 

public class ViewTransactionsBuilder implements Builder<Region>{
	Stage stage;
	ListView<Transaction> transactions = new ListView<Transaction>();
	public ViewTransactionsBuilder(Stage stage) {
		this.stage = stage;
	}

	@Override
	public Region build() {
		VBox result = new VBox(buttonGrid());
		result.getChildren().add(transactions);
		return result;
	}
	
	private Node createButton(String label,int flag) {
		Button result = new Button(label);
		result.setOnAction(e->{
			transactions(flag);
		});
		result.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
		result.setAlignment(Pos.CENTER);
		return result;
	}
	
	private Node buttonGrid() {
		GridPane result = new GridPane();
		result.setHgap(10);
		result.setVgap(10);
		result.add(createButton("View All Transactions",0), 0, 0);
		result.add(createButton("View Repeating Transactions",5), 1, 0);
		result.add(createButton("View Transactions With No Assigned Buyer",1), 2, 0);
		result.add(createButton("View Transactions With No Assigned Category",2), 0, 1);
		result.add(createButton("View Assigned Transactions",3), 1, 1);
		result.add(createButton("Return to Main Menu",4), 2, 1);
		result.setPadding(new Insets(10,10,10,10));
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
			MainLayoutController controller = new MainLayoutController(stage);
			stage.setTitle("Family Financial Tracker");
			stage.setScene(new Scene(controller.getView(),600,400));
		}
	}
}











