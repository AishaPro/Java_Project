package Assignment;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.SplitPane;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.text.Font;
import javafx.scene.text.Text;
import javafx.scene.effect.DropShadow;
import javafx.stage.Stage;

import static javafx.scene.text.FontWeight.BOLD;

public class Dashboard extends Application {
    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) {
        Image logo = new Image("/icon.png");

        VBox vbox1 = vBox1();
        vbox1.setAlignment(Pos.CENTER);
        VBox vbox2 = vBox2();
        vbox2.setAlignment(Pos.CENTER);

        SplitPane splitPane = new SplitPane();
        splitPane.getItems().addAll(vbox1, vbox2);
        splitPane.setDividerPositions(0.4);


        Scene scene = new Scene(splitPane, 800,500);
        stage.setTitle("EcoBites");
        stage.setScene(scene);
        stage.setWidth(800);
        stage.setHeight(500);
        stage.setResizable(false);
        stage.getIcons().add(logo);
        stage.show();
    }

    public VBox vBox1(){
        Image logo = new Image("/icon.png");
        ImageView logoview = new ImageView(logo);
        logoview.setFitWidth(350);
        logoview.setFitHeight(350);
        logoview.setPreserveRatio(true);

        VBox vbox = new VBox(logoview);
        vbox.setStyle("-fx-background-color: #D2E7D3;");

        return vbox;
    }

    public VBox vBox2() {
        DropShadow shadow = new DropShadow();
        shadow.setRadius(1);
        shadow.setOffsetX(3);
        shadow.setOffsetY(3);
        shadow.setColor(Color.BLACK);

        Text ecoBitesRestaurant = new Text("EcoBites Restaurant");
        ecoBitesRestaurant.setStyle("-fx-text-fill: #757575; -fx-font-size: 36px; -fx-font-family: 'Cooper Black'; -fx-font-weight: bold; -fx-spacing: 10px;");

        Text welcome = new Text("Welcome!");
        welcome.setFont(Font.font("Roboto", BOLD, 30));
        welcome.setStyle("-fx-text-fill: #333333; -fx-font-family: 'Roboto'; -fx-spacing: 20px;");

        Text choose = new Text("Please choose an option:");
        choose.setStyle("-fx-text-fill: #757575; -fx-font-size: 16px; -fx-font-family: 'Roboto'; -fx-font-weight: bold; -fx-spacing: 10px;");

        Button adminButton = Helper.createStyledButton("Admin");
        adminButton.setOnAction(e ->{
            Stage currentStage = (Stage) adminButton.getScene().getWindow();
            currentStage.close();
            adminRegLogin adminRegLog = new adminRegLogin();
            adminRegLog.start(new Stage());
        });

        Button beneficiaryButton = Helper.createStyledButton("Beneficiary");
        beneficiaryButton.setOnAction(e ->{
            Stage currentStage = (Stage) beneficiaryButton.getScene().getWindow();
            currentStage.close();
            beneficiaryRegLogin beneficiaryRegLogin = new beneficiaryRegLogin();
            beneficiaryRegLogin.start(new Stage());
        });

        Button customerButton = Helper.createStyledButton("Customer");
        customerButton.setOnAction(e ->{
            Stage currentStage = (Stage) customerButton.getScene().getWindow();
            currentStage.close();
            CustomerRegLogin customerRegLogin = new CustomerRegLogin();
            customerRegLogin.start(new Stage());
        });

        VBox.setMargin(ecoBitesRestaurant, new Insets(0, 0, 0, 0));
        VBox.setMargin(welcome, new Insets(50, 0, 0, 0));
        VBox.setMargin(choose, new Insets(50, 0, 0, 0));
        VBox.setMargin(adminButton, new Insets(10, 0, 0, 0));

        HBox.setMargin(beneficiaryButton, new Insets(0, 10, 0, 0));
        HBox.setMargin(customerButton, new Insets(0, 10, 0, 0));

        HBox hBox = new HBox();
        hBox.getChildren().addAll(beneficiaryButton,customerButton);
        hBox.setAlignment(Pos.CENTER);

        VBox vBox = new VBox(20);
        vBox.setStyle("-fx-background-color: #A5D6A7; -fx-padding: 10px; -fx-alignment: center;");
        vBox.getChildren().addAll(ecoBitesRestaurant, welcome, choose, adminButton, hBox);

        return vBox;
    }
}
