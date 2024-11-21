package main.java.team12.fft;

import javafx.application.Application;
import javafx.stage.Stage;
import main.java.team12.fft.view.controllers.BankTransactionController;
import team12.fft.model.BankTransaction;
import main.java.team12.fft.view.builders.BankTransactionView;

public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        BankTransactionView view = new BankTransactionView(primaryStage);

       
       BankTransactionController controller = new BankTransactionController(view, null);
       
       view.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
