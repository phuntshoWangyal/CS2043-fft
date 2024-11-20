package main.java.team12.fft.view.builders;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.stage.FileChooser;
import javafx.stage.Stage;

import java.io.File;

//contributing author Phuntsho Wangyal Galay
public class BankTransactionView {
    private Stage stage;
    private Button uploadButton;
    private Button saveButton;
    private Label statusLabel;

    public BankTransactionView(Stage primaryStage) {
        this.stage = primaryStage;
        this.stage.setTitle("Bank Transaction Manager");

        // UI components
        uploadButton = new Button("Upload CSV");
        saveButton = new Button("Save to File");
        statusLabel = new Label("Status: Waiting for action");

        // Layout
        VBox layout = new VBox(15);
        layout.setAlignment(Pos.CENTER);
        layout.getChildren().addAll(uploadButton, saveButton, statusLabel);

        // Scene setup
        Scene scene = new Scene(layout, 400, 200);
        this.stage.setScene(scene);
    }

    public void show() {
        stage.show();
    }

    public File showFileChooser(String title, boolean saveDialog) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle(title);

        if (saveDialog) {
            return fileChooser.showSaveDialog(stage);
        } else {
            return fileChooser.showOpenDialog(stage);
        }
    }

    public void addUploadButtonListener(Runnable action) {
        uploadButton.setOnAction(event -> action.run());
    }

    public void addSaveButtonListener(Runnable action) {
        saveButton.setOnAction(event -> action.run());
    }

    public void updateStatus(String message) {
        statusLabel.setText("Status: " + message);
    }
}
