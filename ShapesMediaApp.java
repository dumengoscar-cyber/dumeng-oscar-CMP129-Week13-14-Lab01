import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.layout.Pane;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.RadialGradient;
import javafx.scene.paint.Stop;


//shape will be a cat
public class ShapesMediaApp extends Application {
    @Override 
    public void start(Stage stage){
        //head/body
    Circle body = new Circle();
    body.setCenterX(110);
    body.setCenterY(105);
    body.setRadius(50);
    body.setFill(Color.ORANGE);
//ears left then right
    Polygon lEar = new Polygon(75, 70, 90, 25, 100, 55);
    lEar.setFill(Color.BLACK);
    Polygon rEar = new Polygon(120, 55, 130, 25, 145, 70);
    rEar.setFill(Color.BLACK);
    //eyes
Rectangle lEye = new Rectangle(85, 95, 10, 20);
Rectangle rEye = new Rectangle(130, 95, 10, 20);

//gradient fill
Stop[] stops = { new Stop(0, Color.GREY), new Stop(1, Color.BLACK)};
//new RadialGradient(0, 0, .5, 0.5, 0.5, true, CycleMethod.NO_CYCLE, stops);
RadialGradient grad = new RadialGradient(0, 0, .5, 1, 0.5, true, CycleMethod.NO_CYCLE, stops);
//fill
lEye.setFill(grad);
rEye.setFill(grad);
    
 Pane drawing = new Pane(body, lEar, rEar, lEye, rEye);
        Scene scene = new Scene(drawing, 320, 210, Color.web("#EAF5FA"));

        stage.setTitle("Drawing with JavaFX Coordinates");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

