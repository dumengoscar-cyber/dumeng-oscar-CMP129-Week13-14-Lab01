
import java.io.File;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.paint.RadialGradient;
import javafx.scene.shape.Circle;
import javafx.scene.shape.Line;
import javafx.stage.Stage;
import javafx.scene.shape.Polygon;
import javafx.scene.shape.Rectangle;
import javafx.scene.paint.CycleMethod;
import javafx.scene.paint.Stop;
import javafx.scene.media.MediaPlayer;
import javafx.scene.media.Media;
import javafx.scene.media.MediaView;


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

RadialGradient grad = new RadialGradient(0, 0, .5, 1, 0.5, true, CycleMethod.NO_CYCLE, stops);
//fill
lEye.setFill(grad);
rEye.setFill(grad);
    
 Pane drawing = new Pane(body, lEar, rEar, lEye, rEye);

    //media player

    //link from mp3 pm

    // String url = "https://archive.org/download/malcolm-todd-chest-pain-i-love-official-visualizer/Malcolm%20Todd%20-%20Chest%20Pain%20%28I%20Love%29%20%28Official%20Visualizer%29.mp3";
    File mediaFile = new File("C://Users//dumeng.oscar//OneDrive - County College of Morris//Comp Sci//compSci2//dumeng-oscar-CMP129-Week13-14-Lab01//media//Malcolm Todd - Chest Pain (I Love) (Official Visualizer).mp3"); 
      Media media = new Media(mediaFile.toURI().toString());

    MediaPlayer player = new MediaPlayer(media);

    Button playButton = new Button("Play");

    playButton.setOnAction(e -> player.play());

    Button stopButton = new Button("Stop");

    stopButton.setOnAction(e -> player.stop());

    VBox root = new VBox(10, drawing, playButton, stopButton);

    Scene scene = new Scene(root, 320, 290, Color.web("#EAF5FA"));
 
    stage.setTitle("Play malcom in the middle MP3");

    stage.setScene(scene);

    stage.show();
     
}
public static void main(String[] args){
    launch(args);
}
}
