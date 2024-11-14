package team12.fft;
import team12.fft.model.*;
import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.geometry.HPos;
import javafx.geometry.Pos;
import javafx.geometry.Insets;
import javafx.scene.control.ListView;
// Contributing Authors: Ian Millican
public class Main extends Application{

	Label label;
	GridPane pane;
	Scene scene;
	StackPane assignPane;
	
	// Contributing Authors: Ian Millican
	@Override
	public void start(Stage primaryStage) {
		primaryStage.setTitle("Family Financial Tracker");
		//buttons
		label = new Label();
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
		primaryStage.show();
	}
	public void assign() {
		label.setText("Please Choose transactions to assign");
		StackPane.setAlignment(label,Pos.TOP_CENTER);
		scene = new Scene(assignPane, 350, 200);
		ListView<BankTransaction> listView = new ListView<>();
		
	}
	
	public static void main(String[] args) {
		launch(args);
	}

}
