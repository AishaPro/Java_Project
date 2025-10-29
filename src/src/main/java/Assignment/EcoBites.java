package Assignment;

import javafx.application.Application;
import javafx.scene.Group;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.stage.StageStyle;

public class EcoBites extends Application {

    @Override
    public void start(Stage primaryStage) {
        Image icon = new Image(getClass().getResourceAsStream("/icon.png"), 500, 500, true, true);


        // Main layout
        Group root = new Group();
        Scene scene = new Scene ( root, 400,500) ;
        primaryStage.getIcons().add(icon);
        primaryStage . setTitle ( " Real work " ) ;
        primaryStage . setScene ( scene ) ;
        primaryStage . show () ;
    }

    public static void main(String[] args) {
        launch(args);
    }
}
