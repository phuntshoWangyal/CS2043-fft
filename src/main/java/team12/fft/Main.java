package team12.fft;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import team12.fft.model.InitializeSystem;
import team12.fft.model.TerminateSystem;
import team12.fft.view.controllers.MainLayoutController;
//Contributing Authors: Ian Millican, Phuntsho Wangyal Galay
public class Main extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
    	VBox mainLayout = new VBox((new MainLayoutController(primaryStage)).getView());
    	primaryStage.setTitle("Family Financial Tracker");
		primaryStage.setScene(new Scene(mainLayout,600,400));;
		primaryStage.show();
    }

    public static void main(String[] args) {
    	InitializeSystem.initialize();
        launch(args);
        TerminateSystem.terminate();
    }
}
