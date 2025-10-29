package Assignment;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.SplitPane;
import javafx.scene.effect.DropShadow;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.stage.Stage;

import static javafx.scene.text.FontWeight.BOLD;

public class beneficiaryRegLogin extends Application {

    public static void main (String[]args){
        launch(args);
    }

    @Override
    public void start (Stage stage) {
        Image logo = new Image("/icon.png");

        SplitPane splitPane = new SplitPane();

        DropShadow shadow = new DropShadow();
        shadow.setRadius(1);
        shadow.setOffsetX(3);
        shadow.setOffsetY(3);
        shadow.setColor(Color.BLACK);

        VBox vbox1 = RegvBox1();
        VBox vbox2 = new VBox(20);
        vbox1.setAlignment(Pos.CENTER);
        vbox2.setAlignment(Pos.CENTER);
        vbox2.setStyle("-fx-background-color: #A5D6A7;");

        Text regLog2 = new Text("Beneficiary");
        regLog2.setFont(Font.font("Roboto", BOLD, 30));

        Text regLog = new Text("Please Register or Login");
        regLog.setFont(Font.font("Roboto", BOLD, 30));

        VBox registerVBox = register();
        VBox loginVBox = login();

        vbox2.setMargin(regLog, new Insets(0,0,0,0));

        vbox2.getChildren().addAll(regLog2, regLog, registerVBox, loginVBox);

        splitPane.getItems().addAll(vbox1, vbox2);

        Scene scene = new Scene(splitPane, 800,500);
        stage.setTitle("EcoBites");
        stage.setScene(scene);
        stage.setWidth(800);
        stage.setHeight(500);
        stage.setResizable(false);
        stage.getIcons().add(logo);
        stage.show();
    }

    public VBox register() {
        Text newUser = new Text("New User");
        Button button1 = Helper.createStyledButton("Register");
        newUser.setFont(Font.font("#B0BEC5", BOLD, 22));
        button1.setOnAction(actionEvent -> {
            Beneficiary beneficiary = new Beneficiary();
            beneficiary.beneficiaryRegistration();
        });
        VBox registerVBox = new VBox(10, newUser, button1);
        registerVBox.setAlignment(Pos.CENTER);
        return registerVBox;
    }

    public VBox login() {
        Text existingUser = new Text("Existing User");
        Button button2 = Helper.createStyledButton("Login");
        existingUser.setFont(Font.font("#B0BEC5", BOLD, 22));
        button2.setOnAction(actionEvent -> {
            Beneficiary beneficiary = new Beneficiary();
            beneficiary.beneficiaryLogin();
        });
        VBox loginVBox = new VBox(10, existingUser, button2);
        loginVBox.setAlignment(Pos.CENTER);
        return loginVBox;
    }



    public VBox RegvBox1(){
        Image logo = new Image("/icon.png");
        ImageView logoview = new ImageView(logo);
        logoview.setFitWidth(350);
        logoview.setFitHeight(350);
        logoview.setPreserveRatio(true);

        VBox vbox = new VBox(logoview);
        vbox.setStyle("-fx-background-color: #D2E7D3;");

        return vbox;
    }
}
