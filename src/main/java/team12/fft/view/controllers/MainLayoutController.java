package main.java.team12.fft.view.controllers;

import main.java.team12.fft.view.builders.MainLayoutViewBuilder;

import javafx.scene.layout.Region;
import javafx.stage.Stage;
import javafx.util.Builder;
// Contributing Author: Ian Millican
public class MainLayoutController {
	private Builder<Region> builder;
	
	public MainLayoutController(Stage stage) {
		builder = new MainLayoutViewBuilder(stage);
	}
	
	public Region getView() {
		return builder.build();
	}
}
