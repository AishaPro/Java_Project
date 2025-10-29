package Assignment;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

public class Beneficiary extends Application {

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        VBox vBox = new VBox();
        vBox.setStyle("-fx-background-color: #A5D6A7; -fx-padding: 10px; -fx-alignment: center;");

        Scene scene = new Scene(vBox, 300, 250);
        primaryStage.setTitle("Beneficiary Login");
        primaryStage.setScene(scene);
        primaryStage.show();
    }

    public void beneficiaryLogin() {
        Image logo = new Image("/icon.png");
        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();
        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();
        Button loginButton = Helper.createStyledButton("Login");
        Label feedbackLabel = new Label();

        GridPane gridPane = new GridPane();
        gridPane.setVgap(10);
        gridPane.setHgap(10);
        gridPane.add(emailLabel, 0, 0);
        gridPane.add(emailField, 1, 0);
        gridPane.add(passwordLabel, 0, 1);
        gridPane.add(passwordField, 1, 1);
        gridPane.add(loginButton, 1, 2);
        gridPane.add(feedbackLabel, 1, 3);

        loginButton.setOnAction(event -> {
            String email = emailField.getText();
            String password = passwordField.getText();

            String beneficiaryId = null;
            Connection conn = null;
            PreparedStatement pstmt = null;
            ResultSet rs = null;

            try {
                conn = DatabaseConnection.getConnection();
                String query = "SELECT beneficiary_id FROM beneficiary WHERE email = ? AND password = ?";
                pstmt = conn.prepareStatement(query);
                pstmt.setString(1, email);
                pstmt.setString(2, password);

                rs = pstmt.executeQuery();

                if (rs.next()) {
                    beneficiaryId = rs.getString("beneficiary_id");
                }

                if (beneficiaryId != null) {
                    feedbackLabel.setText("Login successful!");
                    Stage currentStage = (Stage) loginButton.getScene().getWindow();
                    currentStage.close();
                    BeneficiaryScreen beneficiaryScreen = new BeneficiaryScreen(beneficiaryId);
                    beneficiaryScreen.start(new Stage());
                } else {
                    feedbackLabel.setText("Invalid email or password.");
                }

            } catch (SQLException | ClassNotFoundException e) {
                e.printStackTrace();
                feedbackLabel.setText("An error occurred while logging in.");
            } finally {
                try {
                    if (rs != null) rs.close();
                    if (pstmt != null) pstmt.close();
                    if (conn != null) conn.close();
                } catch (SQLException e) {
                    e.printStackTrace();
                }
            }
        });

        VBox vBox = new VBox(10, gridPane);
        vBox.setStyle("-fx-background-color: #A5D6A7; -fx-padding: 10px; -fx-alignment: center;");

        Stage loginStage = new Stage();
        Scene scene = new Scene(vBox, 300, 400);
        loginStage.setTitle("Beneficiary Login");
        loginStage.setHeight(500);
        loginStage.setWidth(800);
        loginStage.setResizable(false);
        loginStage.getIcons().add(logo);
        loginStage.setScene(scene);
        loginStage.show();
    }


    public boolean validateLogin(String email, String password) {
        String query = "SELECT email, password FROM customer WHERE email = ? AND password = ?";

        try (Connection con = DatabaseConnection.getConnection();
             PreparedStatement prepared = con.prepareStatement(query)) {

            prepared.setString(1, email);
            prepared.setString(2, password);

            ResultSet rs = prepared.executeQuery();
            if (rs.next()) {
                String storedPassword = rs.getString("password");
                return password.equals(storedPassword);
            }
        } catch (SQLException | ClassNotFoundException ex) {
            ex.printStackTrace();
        }
        return false;
    }

    public void beneficiaryRegistration() {
        Image logo = new Image("/icon.png");
        Label firstNameLabel = new Label("First name:");
        TextField firstNameField = new TextField();

        Label lastNameLabel = new Label("Last name:");
        TextField lastNameField = new TextField();

        Label emailLabel = new Label("Email:");
        TextField emailField = new TextField();

        Label passwordLabel = new Label("Password:");
        PasswordField passwordField = new PasswordField();

        Label phoneNumberLabel = new Label("Phone number:");
        TextField phoneNumberField = new TextField();

        Label houseNumberLabel = new Label("House number:");
        TextField houseNumberField = new TextField();

        Label addLineLabel = new Label("Address line:");
        TextField addLineField = new TextField();

        Label cityLabel = new Label("City:");
        TextField cityField = new TextField();

        Label postCodeLabel = new Label("Post code:");
        TextField postCodeField = new TextField();

        GridPane gridPane = new GridPane();
        gridPane.setHgap(10);
        gridPane.setVgap(15);

        gridPane.add(firstNameLabel, 0, 0);
        gridPane.add(firstNameField, 1, 0);
        gridPane.add(lastNameLabel, 0, 1);
        gridPane.add(lastNameField, 1, 1);
        gridPane.add(emailLabel, 0, 2);
        gridPane.add(emailField, 1, 2);
        gridPane.add(passwordLabel, 0, 3);
        gridPane.add(passwordField, 1, 3);
        gridPane.add(phoneNumberLabel, 0, 4);
        gridPane.add(phoneNumberField, 1, 4);
        gridPane.add(houseNumberLabel, 0, 5);
        gridPane.add(houseNumberField, 1, 5);
        gridPane.add(addLineLabel, 0, 6);
        gridPane.add(addLineField, 1, 6);
        gridPane.add(cityLabel, 0, 7);
        gridPane.add(cityField, 1, 7);
        gridPane.add(postCodeLabel, 0, 8);
        gridPane.add(postCodeField, 1, 8);

        Button registerButton = Helper.createStyledButton("Register");
        registerButton.setOnAction(e -> {
            String firstName = firstNameField.getText();
            String lastName = lastNameField.getText();
            String email = emailField.getText();
            String password = passwordField.getText();
            String phoneNumber = phoneNumberField.getText();
            String houseNumber = houseNumberField.getText();
            String addLine = addLineField.getText();
            String city = cityField.getText();
            String postCode = postCodeField.getText();
            Stage currentStage = (Stage) registerButton.getScene().getWindow();
            currentStage.close();
            beneficiaryLogin();

            try (Connection con = DatabaseConnection.getConnection()) {
                String sql = "INSERT INTO beneficiary (first_name, last_name, email, password, phone_number, house_num, add_line, city, post_code) VALUES (?, ?, ?, ?, ?, ?, ?, ?, ?)";
                PreparedStatement preparedStatement = con.prepareStatement(sql);
                preparedStatement.setString(1, firstName);
                preparedStatement.setString(2, lastName);
                preparedStatement.setString(3, email);
                preparedStatement.setString(4, password);
                preparedStatement.setString(5, phoneNumber);
                preparedStatement.setString(6, houseNumber);
                preparedStatement.setString(7, addLine);
                preparedStatement.setString(8, city);
                preparedStatement.setString(9, postCode);

                preparedStatement.executeUpdate();
                System.out.println("Beneficiary registered successfully.");
            } catch (SQLException | ClassNotFoundException ex) {
                ex.printStackTrace();
            }
        });

        VBox vBox = new VBox(40, gridPane, registerButton);
        vBox.setStyle("-fx-background-color: #A5D6A7; -fx-padding: 10px; -fx-alignment: center;");

        Stage registrationStage = new Stage();
        Scene scene = new Scene(vBox, 300, 400);
        registrationStage.setTitle("Beneficiary Registration");
        registrationStage.setHeight(500);
        registrationStage.setWidth(800);
        registrationStage.setResizable(false);
        registrationStage.getIcons().add(logo);
        registrationStage.setScene(scene);
        registrationStage.show();
    }

    public VBox vBox2(){
        Image logo = new Image("/icon.png");
        ImageView logoview = new ImageView(logo);
        logoview.setFitWidth(350);
        logoview.setFitHeight(350);
        logoview.setPreserveRatio(true);

        VBox side1 = new VBox(logoview);
        side1.setStyle("-fx-background-color: #D2E7D3;");

        return side1;
    }
}
