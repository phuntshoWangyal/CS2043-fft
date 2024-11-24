package main.java.team12.fft;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import main.java.team12.fft.view.controllers.BankTransactionController;
import main.java.team12.fft.view.controllers.MainLayoutController;
import main.java.team12.fft.view.builders.BankTransactionView;
//Contributing Authors: Ian Millican, Phuntsho Wangyal Galay
public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
    	VBox mainLayout = new VBox((new MainLayoutController(primaryStage)).getView());
    	primaryStage.setTitle("Family Financial Tracker");
		primaryStage.setScene(new Scene(mainLayout,400,200));;
		primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
