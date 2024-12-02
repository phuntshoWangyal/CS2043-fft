package team12.fft.view.builders;

import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Region;
import javafx.stage.Stage;
import javafx.util.Builder;
import team12.fft.model.BankTransactionRepo;
import team12.fft.view.controllers.AssignTransactionController;
import team12.fft.view.controllers.BankTransactionController;
import team12.fft.view.controllers.EditBuyerCategoryController;
import team12.fft.view.controllers.ViewTransactionController;
// Contributing Author: Ian Millican, Phuntsho Wangyal Galay
public class MainLayoutViewBuilder implements Builder<Region>{
	Stage stage;
	public MainLayoutViewBuilder(Stage stage) {
		this.stage = stage;
	}

	@Override
	public Region build() {
		
		GridPane results = new GridPane();
		results.add(buttonBuild("Upload Bank Statement",2),0,0);
		results.add(buttonBuild("Assign Transactions",1),1,0);
		results.add(buttonBuild("Save Ledger",3),0,1);
		results.add(buttonBuild("View Transactions",4),1,1);
		results.add(buttonBuild("Edit Buyers/Categories",5),0, 2);
		results.setPadding(new Insets(10,10,10,10));
		results.setHgap(10);
		results.setVgap(10);
		
		return results;
	}
	
	private Node buttonBuild(String label, int num) {
		Button result = new Button(label);
		switch (num) {
		case 1: 
			result.setOnAction(e-> {
				AssignTransactionController controller = new AssignTransactionController();
				stage.setScene(new Scene(controller.getView(),600,400));
				stage.setTitle("Assign Transactions");
			});
			break;
		case 2:
			result.setOnAction(e -> {
		        try {
		  
		            BankTransactionViewBuilder viewBuilder = new BankTransactionViewBuilder(stage);

		            
		            BankTransactionRepo transactionRepo = new BankTransactionRepo(null);
		            BankTransactionController controller = new BankTransactionController(viewBuilder, transactionRepo);

		            // Build the view and set it as the new scene
		            Scene uploadScene = new Scene(viewBuilder.build(), 600, 400);
		            stage.setScene(uploadScene);
		            stage.setTitle("Upload Bank Statement");
		        } catch (Exception ex) {
		            ex.printStackTrace();
		            System.out.println("Failed to initialize the Upload Bank Statement page.");
		        }
		    });
			break;
		case 3:
			// Do later
			result.setOnAction(e-> {
				System.out.println("This will allow us to save a ledger.");
			});
			break;
		case 4:
			result.setOnAction(e->{
				ViewTransactionController controller = new ViewTransactionController(stage);
				stage.setScene(new Scene(controller.getView(),800,400));
				stage.setTitle("This will allow us to vieww specific transactions");
			});
			break;
		case 5:
			result.setOnAction(e->{
				EditBuyerCategoryController controller = new EditBuyerCategoryController(stage);
				stage.setScene(new Scene(controller.getView(),800,400));
				stage.setTitle("This will allow us to edit buyer and category labels");
			});
		}
		result.setMaxSize(Double.MAX_VALUE, Double.MAX_VALUE);
		result.setAlignment(Pos.CENTER);
		return result;
	}

}
