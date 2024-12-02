package team12.fft.view.builders;

import javafx.geometry.Pos;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.Region;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;
import javafx.scene.Scene;
import javafx.util.Builder;

import java.io.File;

public class BankTransactionViewBuilder implements Builder<Region> {
    private final Stage stage;
    private Runnable uploadHandler; 
    private Runnable saveHandler; 
    private Label statusLabel; 

    public BankTransactionViewBuilder(Stage stage) {
        this.stage = stage;
    }

    @Override
    public Region build() {
        VBox layout = new VBox(15); 
        layout.setAlignment(Pos.CENTER); 

  
        layout.getChildren().addAll(
                createUploadButton(),
                // createSaveButton(),
                createBackButton(),
                createStatusLabel()
        );

        return layout;
    }

    private Node createUploadButton() {
        Button button = new Button("Upload CSV");
        button.setOnAction(event -> {
            if (uploadHandler != null) {
                uploadHandler.run();
            }
        });
        return button;
    }

//    private Node createSaveButton() {
//        Button button = new Button("Save Transactions");
//        button.setOnAction(event -> {
//            if (saveHandler != null) {
//                saveHandler.run();
//            }
//        });
//        return button;
//    }
 private Node createBackButton() {
        Button button = new Button("Back to Main Menu");
        button.setOnAction(evt -> {
            
            MainLayoutViewBuilder mainLayout = new MainLayoutViewBuilder(stage);
            Scene mainScene = new Scene(mainLayout.build(), 600, 400);
            stage.setScene(mainScene);
            stage.setTitle("Family Financial Tracker");
        });
        return button;
    }
    private Label createStatusLabel() {
        statusLabel = new Label("Status: Waiting for action");
        return statusLabel;
    }

    public File showFileChooser(String title, boolean save) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(title);

     
        fileChooser.getExtensionFilters().addAll(
                new FileChooser.ExtensionFilter("CSV Files", "*.csv"),
                new FileChooser.ExtensionFilter("Object Files", "*.obj")
        );

        return save ? fileChooser.showSaveDialog(stage) : fileChooser.showOpenDialog(stage);
    }

    public void updateStatus(String message) {
        if (statusLabel != null) {
            statusLabel.setText("Status: " + message);
        }
    }

    
    public void addUploadButtonListener(Runnable handler) {
        this.uploadHandler = handler;
    }

   
//    public void addSaveButtonListener(Runnable handler) {
//        this.saveHandler = handler;
//    }

    public Stage getStage() {
        return stage;
    }
}
