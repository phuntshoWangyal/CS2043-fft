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

	Buyer chosenBuyer;
	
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
		viewTransactions.setOnAction(e->viewTransactions());
		upload.setOnAction
		
		viewTransactions.setMaxWidth(Double.MAX_VALUE);
        upload.setMaxWidth(Double.MAX_VALUE);
        assign.setMaxWidth(Double.MAX_VALUE);
        viewLedger.setMaxWidth(Double.MAX_VALUE);
        viewTransactions.setMaxHeight(Double.MAX_VALUE);
        upload.setMaxHeight(Double.MAX_VALUE);
        assign.setMaxHeight(Double.MAX_VALUE);
        viewLedger.setMaxHeight(Double.MAX_VALUE);
        
		label.setText("Welcome to the Family Financial Tracker!\nWhat would you like to do?");
		GridPane pane = new GridPane();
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
		Scene scene = new Scene(pane, 350, 200);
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
        Stage secondaryStage = new Stage();
        secondaryStage.setTitle("Assigning Transactions");
		secondaryStage.setWidth(500);
		secondaryStage.setHeight(400);
		// The transactions to be displayed		ArrayList<StoredTransaction> 
//		ArrayList<StoredTransaction> lst = new ArrayList<StoredTransaction>();
		//ChatGPT generated 20 of these entries (I wanted to make sure it would Scroll if we had too many to fit)
//		lst.add(new StoredTransaction("10/18/1014", "Gas",new Money("50.43")));
//		lst.add(new StoredTransaction("01/25/2023", "Groceries", new Money("120.67")));
//		lst.add(new StoredTransaction("02/14/2023", "Valentine's Gift", new Money("89.99")));
//		lst.add(new StoredTransaction("03/11/2023", "Electric Bill", new Money("78.45")));
//		lst.add(new StoredTransaction("04/03/2023", "Internet", new Money("59.99")));
//		lst.add(new StoredTransaction("05/19/2023", "Rent", new Money("1200.00")));
//		lst.add(new StoredTransaction("06/22/2023", "Dining Out", new Money("47.23")));
//		lst.add(new StoredTransaction("07/15/2023", "Car Wash", new Money("25.50")));
//		lst.add(new StoredTransaction("08/02/2023", "Clothing", new Money("150.89")));
//		lst.add(new StoredTransaction("09/09/2023", "Subscription", new Money("9.99")));
//		lst.add(new StoredTransaction("10/21/2023", "Gas", new Money("45.60")));
//		lst.add(new StoredTransaction("11/11/2023", "Gift", new Money("30.00")));
//		lst.add(new StoredTransaction("12/25/2023", "Holiday Shopping", new Money("250.75")));
//		lst.add(new StoredTransaction("01/05/2024", "Coffee", new Money("15.80")));
//		lst.add(new StoredTransaction("02/28/2024", "Gym Membership", new Money("40.00")));
//		lst.add(new StoredTransaction("03/17/2024", "St. Patrick's Celebration", new Money("60.55")));
//		lst.add(new StoredTransaction("04/20/2024", "Concert Tickets", new Money("120.00")));
//		lst.add(new StoredTransaction("05/30/2024", "Insurance", new Money("500.00")));
//		lst.add(new StoredTransaction("06/14/2024", "Groceries", new Money("95.33")));
//		lst.add(new StoredTransaction("07/07/2024", "Streaming Service", new Money("14.99")));
//		lst.add(new StoredTransaction("08/19/2024", "Pet Supplies", new Money("63.20")));
//		ObservableList<StoredTransaction> transactionList = FXCollections.<StoredTransaction>observableArrayList(lst);

		ObservableList<StoredTransaction> transactionList = FXCollections.<StoredTransaction>observableArrayList(StoredTransactionWorker.getList(1));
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
        HashMap<StoredTransaction,Label> labelMap = new HashMap<>();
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
		Scene newScene = new Scene(vBoxFinal, 300, 200);
        secondaryStage.setScene(newScene);
        secondaryStage.show();
	}
	// Contributing Author: Ian Millican
	public void viewTransactions() {
		Stage secondaryStage = new Stage();
		Label topLabel = new Label("Here are the current Transactions on your bank statement");
		GridPane pane = new GridPane();
		pane.setHgap(10);
        pane.setVgap(10);
        //Position is col,row
        pane.add(new Label("Date"),0, 0);
        pane.add(new Label("Description"),1, 0);
        pane.add(new Label("Credit"),2, 0);
        pane.add(new Label("Debit"),3, 0);
        pane.add(new Label("Buyer"),4, 0);
        VBox vbox = new VBox(topLabel, pane);
        GridPane.setHalignment(topLabel, HPos.CENTER);
        Scene scene = new Scene(vbox);
        secondaryStage.setScene(scene);
        secondaryStage.setHeight(250);
        secondaryStage.setWidth(500);
        secondaryStage.show();
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
