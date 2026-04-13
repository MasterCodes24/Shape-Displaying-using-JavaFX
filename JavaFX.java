import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;

public class JavaFX extends Application {

    @Override
    public void start(Stage stage) {

        // Create a circle
        Circle circle = new Circle();
        circle.setCenterX(300);
        circle.setCenterY(200);
        circle.setRadius(100);
        circle.setFill(Color.LIGHTBLUE);
        circle.setStroke(Color.BLACK);

        // Group
        Group root = new Group(circle);

        // Scene
        Scene scene = new Scene(root,600,400);

        stage.setTitle("JavaFX Shape Example");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}