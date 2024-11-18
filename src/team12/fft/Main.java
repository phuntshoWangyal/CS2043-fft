package team12.fft;
import java.util.ArrayList;
import java.util.HashMap;

import team12.fft.datastore.AbstractReader;
import team12.fft.model.*;
import javafx.application.Application;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.StackPane;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.geometry.Orientation;
import javafx.scene.control.ListView;
import javafx.scene.control.ScrollPane;
import javafx.scene.input.MouseEvent;
import javafx.scene.control.ComboBox;
// Contributing Authors: Ian Millican
public class Main extends Application{

	GridPane pane;
	Scene scene;
	StackPane assignPane;
	Stage secondaryStage;
	Buyer chosenBuyer = null;
 	HashMap<StoredTransaction,Label> labelMap = new HashMap<>();
	
	// Contributing Authors: Ian Millican
	@Override
	public void start(Stage primaryStage) {
		// Initialize buyer, storedTransaction, Category
		//
		//
		//
		//
		primaryStage.setTitle("Family Financial Tracker");
		//buttons
		Label label = new Label();
		Button assign = new Button("Assign Transactions");
		Button upload = new Button("Upload Bank Statemnt");
		Button viewTransactions = new Button("View Transactions");
		Button viewLedger = new Button("View Ledger");
		
		assign.setOnAction(e->assign());
		
		viewTransactions.setMaxWidth(Double.MAX_VALUE);
        upload.setMaxWidth(Double.MAX_VALUE);
        assign.setMaxWidth(Double.MAX_VALUE);
        viewLedger.setMaxWidth(Double.MAX_VALUE);
        viewTransactions.setMaxHeight(Double.MAX_VALUE);
        upload.setMaxHeight(Double.MAX_VALUE);
        assign.setMaxHeight(Double.MAX_VALUE);
        viewLedger.setMaxHeight(Double.MAX_VALUE);
        
		label.setText("Welcome to the Family Financial Tracker!\nWhat would you like to do?");
		pane = new GridPane();
		pane.setHgap(10);
        pane.setVgap(10);
        pane.add(label, 0, 0,4,2);
        GridPane.setHalignment(label, HPos.CENTER);
        // Position is column, row
        pane.add(assign,0,2);
        pane.add(upload,1,2);
        pane.add(viewTransactions,0,3);
        pane.add(viewLedger,1,3);
        pane.setPadding(new Insets(10,15,10,15));
		scene = new Scene(pane, 350, 200);
		primaryStage.setScene(scene);
		primaryStage.setWidth(500);
		primaryStage.setHeight(250);
		primaryStage.show();
	}
	// Contributing Author Ian Millican
	public void assign() {
		//Creating new window
		Label newLabel = new Label();
		newLabel.setText("Please Choose transactions to assign");
		StackPane.setAlignment(newLabel,Pos.TOP_CENTER);
        secondaryStage = new Stage();
        secondaryStage.setTitle("Assigning Transactions");
		secondaryStage.setWidth(500);
		secondaryStage.setHeight(400);
		//
		// This needs to retrieve all the unassigned transactions and a list of all buyers from the datastore but i don't know how to do that yet
		// Testing with Strings instead
		
		ArrayList<StoredTransaction> lst = new ArrayList<StoredTransaction>();
		//ChatGPT generated 20 of these entries (I wanted to make sure it would Scroll if we had too many to fit)
		lst.add(new StoredTransaction("10/18/1999","Gas",new Money("90.00")));
		lst.add(new StoredTransaction("10/17/1999","Bowling",new Money("75.00")));
		lst.add(new StoredTransaction("10/20/1999","Grocery",new Money("100.00")));
		lst.add(new StoredTransaction("10/29/1999","Insurance",new Money("130.00")));
		lst.add(new StoredTransaction("10/21/1999", "Dining", new Money("45.50")));
		lst.add(new StoredTransaction("10/22/1999", "Coffee", new Money("15.75")));
		lst.add(new StoredTransaction("10/23/1999", "Movie", new Money("20.00")));
		lst.add(new StoredTransaction("10/24/1999", "Parking", new Money("10.00")));
		lst.add(new StoredTransaction("10/25/1999", "Books", new Money("60.00")));
		lst.add(new StoredTransaction("10/26/1999", "Gym", new Money("35.00")));
		lst.add(new StoredTransaction("10/27/1999", "Clothing", new Money("120.00")));
		lst.add(new StoredTransaction("10/28/1999", "Electronics", new Money("250.00")));
		lst.add(new StoredTransaction("10/30/1999", "Pharmacy", new Money("30.00")));
		lst.add(new StoredTransaction("10/31/1999", "Subscription", new Money("15.00")));
		lst.add(new StoredTransaction("11/01/1999", "Pet Supplies", new Money("50.00")));
		lst.add(new StoredTransaction("11/02/1999", "Utilities", new Money("110.00")));
		lst.add(new StoredTransaction("11/03/1999", "Concert", new Money("75.00")));
		lst.add(new StoredTransaction("11/04/1999", "Taxi", new Money("25.00")));
		lst.add(new StoredTransaction("11/05/1999", "Lunch", new Money("30.00")));
		lst.add(new StoredTransaction("11/06/1999", "Hardware", new Money("85.00")));
		lst.add(new StoredTransaction("11/07/1999", "Software", new Money("150.00")));
		lst.add(new StoredTransaction("11/08/1999", "Donations", new Money("40.00")));
		lst.add(new StoredTransaction("11/09/1999", "Spa", new Money("95.00")));
		lst.add(new StoredTransaction("11/10/1999", "Music", new Money("20.00")));


		//
		// The transactions to be displayed		
		ObservableList<StoredTransaction> transactionList = FXCollections.<StoredTransaction>observableArrayList(lst);
		//ObservableList<StoredTransaction> transactionList = FXCollections.<StoredTransaction>observableArrayList(StoredTransactionWorker.getList(1));
		ListView<StoredTransaction> viewedTransactions = new ListView<>(transactionList);
		viewedTransactions.setOrientation(Orientation.VERTICAL);
		viewedTransactions.setPrefSize(800, 1200);
		
		// The buyers we can choose from
//		BuyerRepo buyerRepo = new BuyerRepo(reader);
//		buyerRepo.load();
		
		ArrayList<Buyer> buyerLst = new ArrayList<Buyer>();//buyerRepo.getList();
		buyerLst.add(new Buyer("Ian"));
		buyerLst.add(new Buyer("Hayden"));
		buyerLst.add(new Buyer("Phuntsho"));
		buyerLst.add(new Buyer("Nyidha"));
		ObservableList<Buyer> buyerList = FXCollections.observableArrayList(buyerLst);
		ComboBox<Buyer> viewedBuyers = new ComboBox<>(buyerList);
		viewedBuyers.setPrefSize(200, 40);
		viewedBuyers.setItems(buyerList);
		viewedBuyers.setOnAction(e -> {
			chosenBuyer = viewedBuyers.getValue();
		});
		//
	
        // HashMap to keep track of what's been selected or not
        HashMap<StoredTransaction,Boolean> selectedOrNot = new HashMap<>(); 
        for(StoredTransaction transaction : transactionList) {
        	//Make sure this is transactionID to have the key be unique
        	selectedOrNot.put(transaction, false);
        }
        // ArrayList to be passed to the method for updating the buyer field in Transaction
        ArrayList<StoredTransaction> toBeAssigned = new ArrayList<StoredTransaction>();
        HBox topRow = new HBox(viewedBuyers);
     	topRow.setSpacing(10);
		VBox vbox = new VBox();
		vbox.setSpacing(10);
        // Button for assigning the transactions button to return to main menu
     	Button assignTransactions = new Button("Assign");
		assignTransactions.setPrefSize(100, 40);
     	assignTransactions.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
     		if(chosenBuyer == null) {
     			newLabel.setText("Please Choose a buyer");
     		} else {
     			for(StoredTransaction t : toBeAssigned) {
     				t.setBuyer(chosenBuyer);
     			}
     			for(StoredTransaction t : toBeAssigned) {
         			vbox.getChildren().remove(labelMap.get(t));
     				selectedOrNot.remove(t);
     				labelMap.remove(t);
     			}
     			
     		}
     	});
     	Button exit = new Button("Return to main menu");
		assignTransactions.setPrefSize(100, 40);
     	exit.setOnAction(e -> secondaryStage.close());
     		//
     	topRow.getChildren().addAll(assignTransactions, exit);
        //Creating a label for each transaction
        for(StoredTransaction transaction : viewedTransactions.getItems()) {
			Label transactionLabel = new Label(transaction.toString());
			labelMap.put(transaction, transactionLabel);
            transactionLabel.setFont(new Font(16));
            transactionLabel.setMinWidth(200);
            //transactionLabel.setPadding(new javafx.geometry.Insets(10));
            transactionLabel.setStyle("-fx-border-color: black; -fx-background-color: white;");

            // Adding a click event to each label to work with highlighting
            transactionLabel.addEventHandler(MouseEvent.MOUSE_CLICKED, event -> {
            boolean selected = selectedOrNot.get(transaction);
            if (selected) {
            	transactionLabel.setStyle("-fx-border-color: black; -fx-background-color: white;"); // Unhighlight
                toBeAssigned.remove(transaction);
            } else {
                transactionLabel.setStyle("-fx-border-color: black; -fx-background-color: lightgray;"); // Highlight
                toBeAssigned.add(transaction);
            }
            selectedOrNot.put(transaction, !selected);
            });
            vbox.getChildren().add(transactionLabel);
		}
        ScrollPane pane = new ScrollPane();
		pane.setContent(vbox);
        pane.setFitToWidth(true);
        VBox vBoxFinal = new VBox(newLabel,topRow,pane);
        vBoxFinal.setSpacing(10);
		Scene scene = new Scene(vBoxFinal, 300, 200);
        secondaryStage.setScene(scene);
        secondaryStage.show();
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
