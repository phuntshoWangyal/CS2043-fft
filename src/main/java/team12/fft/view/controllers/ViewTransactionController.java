package team12.fft.view.controllers;

import javafx.scene.layout.Region;
import javafx.stage.Stage;
import team12.fft.view.builders.ViewTransactionsBuilder;
//Contributing Author: Ian Millican 

public class ViewTransactionController {
	private ViewTransactionsBuilder builder;
	public ViewTransactionController(Stage stage) {
		builder = new ViewTransactionsBuilder(stage);
	}
	public Region getView() {
		return builder.build();
	}
}
