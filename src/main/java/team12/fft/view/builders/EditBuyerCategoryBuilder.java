package team12.fft.view.builders;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.geometry.Insets;
import javafx.scene.Node;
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
//Contributing Author: Ian Millican 
public class EditBuyerCategoryBuilder implements Builder<Region>{
	
	private Stage stage;
	private ListView<Buyer> buyerList = new ListView<Buyer>(FXCollections.observableArrayList(BuyerWorker.getList()));
	private ListView<Category> categoryList = new ListView<Category>(FXCollections.observableArrayList(CategoryWorker.getList()));
	private SimpleStringProperty newBuyerName = new SimpleStringProperty("");
	
	public EditBuyerCategoryBuilder(Stage stage) {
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
		return result;
	}

	private Node secondRow() {
		HBox result = new HBox(newBuyerButton());
		result.getChildren().add(changeCategoryNameButton());
		return result;
	}

	private Node changeCategoryNameButton() {
		Button result = new Button("Change Category Name");
		result.setOnAction(e->{
			
		});
		return result;
	}

	private Node bothLists() {
		HBox result = new HBox(buyerList);
		result.getChildren().add(categoryList);
		result.setPadding(new Insets(10,10,10,10));
		result.setSpacing(10);
		return result;
	}

	private Node topRow() {
		HBox result = new HBox(newBuyerField());
		result.getChildren().add(editCategoryField());
		result.setPadding(new Insets(10,10,10,10));
		result.setSpacing(10);
		return result;
	}

	private Node editCategoryField() {
		TextField result = new TextField();
		result.setPromptText("Enter the new category name...");
		result.setStyle("-fx-prompt-text-fill: gray;");
		newBuyerName.bind(result.textProperty());
		result.setMinWidth(300);
		return result;
	}

	private Node newBuyerButton() {
		Button result = new Button("Create New Buyer");
		result.setOnAction(e->{
			EditBuyerCategoryController.createNewBuyer(newBuyerName.getValue());
		});
		return result;
	}

	private Node newBuyerField() {
		TextField result = new TextField();
		result.setPromptText("Enter the new buyers name...");
		result.setStyle("-fx-prompt-text-fill: gray;");
		newBuyerName.bind(result.textProperty());
		result.setMinWidth(300);
		return result;
	}
}
