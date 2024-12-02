package team12.fft.view.builders;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Node;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.ListView;
import javafx.scene.control.TextField;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import javafx.util.Builder;
import team12.fft.model.Buyer;
import team12.fft.model.BuyerWorker;
import team12.fft.model.Category;
import team12.fft.model.CategoryWorker;
import team12.fft.view.controllers.EditBuyerCategoryController;
import team12.fft.view.controllers.MainLayoutController;
//Contributing Author: Ian Millican 
public class EditBuyerCategoryBuilder implements Builder<Region>{
	
	private Stage stage;
	private ListView<Buyer> buyerList = new ListView<Buyer>(BuyerWorker.getObservableList());
	private ListView<Category> categoryList = new ListView<Category>(CategoryWorker.getObservableList());
	private SimpleStringProperty newBuyerName = new SimpleStringProperty("");
	private SimpleStringProperty editBuyerName = new SimpleStringProperty("");
	private SimpleStringProperty newCategoryName = new SimpleStringProperty("");
	private Buyer selectedBuyer;
	private Category selectedCategory;
	private TextField newBuyerField;
	private TextField editBuyerField;
	private TextField newCategoryField;
	
	public EditBuyerCategoryBuilder(Stage stage) {
		categoryList.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue)->{
			selectedCategory = categoryList.getSelectionModel().getSelectedItem();
		});
		buyerList.getSelectionModel().selectedItemProperty().addListener((observable, oldValue, newValue)->{
			selectedBuyer = buyerList.getSelectionModel().getSelectedItem();
		});
		this.stage = stage;
	}

	@Override
	public Region build() {
		VBox result = new VBox();
		result.setPadding(new Insets(10,10,10,10));
		result.setSpacing(10);
		result.getChildren().add(topRow());
		result.getChildren().add(secondRow());
		result.getChildren().add(bothLists());
		result.getChildren().add(editBuyerTextFieldRow());
		result.getChildren().add(bottomButtons());
		
		return result;
	}

	private Node editBuyerTextFieldRow() {
		HBox result = new HBox();
		Region editBuyer = (Region) editBuyer();
		editBuyer.prefWidthProperty().bind(result.widthProperty().divide(2));
		result.getChildren().add(editBuyer);
		Region removeBuyer = (Region) removeBuyer();
		removeBuyer.prefWidthProperty().bind(result.widthProperty().divide(2));
		result.getChildren().add(removeBuyer);
		result.setPadding(new Insets(10,10,10,10));
		result.setSpacing(10);
		return result;
	}
	
	private Node removeBuyer() {
		Button result = new Button("Remove Selected Buyer");
		result.setOnAction(e->{
			if(selectedBuyer != null) {
				BuyerWorker.removeBuyer(selectedBuyer);
			}
		});
		return result;
	}

	private Node editBuyer() {
		TextField result = new TextField();
		result.setPromptText("Enter the new name for the selected Buyer...");
		result.setStyle("-fx-prompt-text-fill: gray;");
		editBuyerName.bind(result.textProperty());
		editBuyerField = result;
		return result;
	}

	private Node bottomButtons() {
		HBox result = new HBox();
		Region newNameButton = (Region) newNameButton();
		newNameButton.prefWidthProperty().bind(result.widthProperty().divide(2));
		result.getChildren().add(newNameButton);
		Region mainMenuButton = (Region) mainMenuButton();
		mainMenuButton.prefWidthProperty().bind(result.widthProperty().divide(2));
		result.getChildren().add(mainMenuButton);
		result.setPadding(new Insets(10,10,10,10));
		result.setSpacing(10);
		return result;
	}

	private Region mainMenuButton() {
		Button result = new Button("Return to Main Menu");
		result.setOnAction(e->{
			MainLayoutController controller = new MainLayoutController(stage);
			stage.setTitle("Family Financial Tracker");
			stage.setScene(new Scene(controller.getView(),600,400));
		});
		return result;
	}

	private Node newNameButton() {
		Button result = new Button("Change Buyer Name");
		result.setOnAction(e->{
			String buyerName = editBuyerName.getValue();
	        if (buyerName != null && !buyerName.trim().isEmpty()) {
	        	Buyer selected = buyerList.getSelectionModel().getSelectedItem();
	        	if(selected != null) {
	        		selected.setName(buyerName);
	        		System.out.println("Buyer renamed to: " + buyerName);
	            
	        		// Reset the TextField and the SimpleStringProperty
	        		editBuyerField.setText("");
	        		buyerList.refresh();
	        	} else {
	        		System.out.println("No buyer selected.");
	        	}
	        } else {
	            System.out.println("Error: New Buyer name is empty.");
	        }
		});
		return result;
	}

	private Node secondRow() {
		Region buyerButton = (Region)newBuyerButton();
		HBox result = new HBox(buyerButton);
		buyerButton.prefWidthProperty().bind(result.widthProperty().divide(2));
		Region categoryButton = (Region)changeCategoryNameButton();
		categoryButton.prefWidthProperty().bind(result.widthProperty().divide(2));
		result.setSpacing(10);
		result.setPadding(new Insets(10,10,10,10));
		result.getChildren().add(categoryButton);
		return result;
	}

	private Node changeCategoryNameButton() {
		Button result = new Button("Change Category Name");
		result.setOnAction(e -> {
	        String newCategoryNameValue = newCategoryName.getValue();
	        if (selectedCategory != null && newCategoryNameValue != null && !newCategoryNameValue.trim().isEmpty()) {
	            selectedCategory.setTitle(newCategoryNameValue);
	            System.out.println("Category renamed to: " + newCategoryNameValue);
	            // Reset the TextField and the SimpleStringProperty
	            newCategoryField.setText("");
	            categoryList.refresh();
	        } else {
	            System.out.println("Error: No category selected or invalid name.");
	        }
	    });
		return result;
	}

	private Node bothLists() {
		HBox result = new HBox();
		buyerList.prefWidthProperty().bind(result.widthProperty().divide(2));
		categoryList.prefWidthProperty().bind(result.widthProperty().divide(2));
		result.getChildren().add(buyerList);
		result.getChildren().add(categoryList);
		result.setPadding(new Insets(10,10,10,10));
		result.setSpacing(10);
		return result;
	}

	private Node topRow() {
		HBox result = new HBox();
		Region buyerField = (Region) newBuyerField();
		Region categoryField = (Region) editCategoryField();
		buyerField.prefWidthProperty().bind(result.widthProperty().divide(2));
		categoryField.prefWidthProperty().bind(result.widthProperty().divide(2));
		result.getChildren().add(buyerField);
		result.getChildren().add(categoryField);
		result.setPadding(new Insets(10,10,10,10));
		result.setSpacing(10);
		return result;
	}

	private Node editCategoryField() {
		TextField result = new TextField();
		result.setPromptText("Enter the new category name...");
		result.setStyle("-fx-prompt-text-fill: gray;");
		newCategoryName.bind(result.textProperty());
		return result;
	}

	private Node newBuyerButton() {
		Button result = new Button("Create New Buyer");
		result.setOnAction(e->{
			String buyerName = newBuyerName.getValue();
	        if (buyerName != null && !buyerName.trim().isEmpty()) {
	            EditBuyerCategoryController.createNewBuyer(buyerName);
	            System.out.println("Buyer added: " + buyerName);
	            
	            // Reset the TextField and the SimpleStringProperty
	            newBuyerField.setText("");
	        } else {
	            System.out.println("Error: Buyer name is empty.");
	        }
		});
		return result;
	}

	private Node newBuyerField() {
		TextField result = new TextField();
		result.setPromptText("Enter the new buyers name...");
		result.setStyle("-fx-prompt-text-fill: gray;");
		newBuyerName.bind(result.textProperty());
		newBuyerField = result;
		return result;
	}
}

