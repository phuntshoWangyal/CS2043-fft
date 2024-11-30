package team12.fft.view.controllers;

import javafx.scene.layout.Region;
import javafx.stage.Stage;
import team12.fft.view.builders.EditBuyerCategoryBuilder;

public class EditBuyerCategoryController {
	private EditBuyerCategoryBuilder builder;
	public EditBuyerCategoryController(Stage stage) {
		builder = new EditBuyerCategoryBuilder(stage);
	}
	public Region getView() {
		return builder.build();
	}
}
