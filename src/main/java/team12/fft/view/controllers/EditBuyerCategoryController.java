package team12.fft.view.controllers;

import javafx.scene.layout.Region;
import javafx.stage.Stage;
import team12.fft.model.Buyer;
import team12.fft.model.BuyerWorker;
import team12.fft.view.builders.EditBuyerCategoryBuilder;
//Contributing Author: Ian Millican 

public class EditBuyerCategoryController {
	private EditBuyerCategoryBuilder builder;
	public EditBuyerCategoryController(Stage stage) {
		builder = new EditBuyerCategoryBuilder(stage);
	}
	public Region getView() {
		return builder.build();
	}
	public static void createNewBuyer(String name) {
		BuyerWorker.getList().add(new Buyer(name));
	}
}
