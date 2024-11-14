import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.StackPane;
import javafx.stage.Stage;
import javafx.geometry.Pos;

public class test extends Application {
    @Override
    public void start(Stage primaryStage) {
        // Create nodes
        Button button = new Button("Click Me");
        Label label = new Label("Overlay Label");

        // Create a StackPane and add the nodes
        StackPane stackPane = new StackPane();
        stackPane.getChildren().addAll(button, label);
        StackPane.setAlignment(label, Pos.TOP_LEFT);


        // Create a scene and add the StackPane to it
        Scene scene = new Scene(stackPane, 300, 200);
        primaryStage.setScene(scene);
        primaryStage.setTitle("StackPane Example");
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}
