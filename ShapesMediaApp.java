import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;
import javafx.scene.shape.Polygon;
//shape will be a cat
public class ShapesMediaApp extends Application {
    @Override 
    public void start(Stage stage){
    Circle body = new Circle();
    body.setCenterX(110);
    body.setCenterY(105);
    body.setRadius(100);
    body.setFill(Color.ORANGE);

    Polygon lEar = new Polygon(35, 45, 55, 35, 225, 45);
    
 Pane drawing = new Pane(body, lEar);
        Scene scene = new Scene(drawing, 320, 210, Color.web("#EAF5FA"));

        stage.setTitle("Drawing with JavaFX Coordinates");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

