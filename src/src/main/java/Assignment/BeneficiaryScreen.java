package Assignment;

import javafx.application.Application;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.*;
import javafx.stage.Stage;
import java.sql.*;

public class BeneficiaryScreen extends Application {
    private String beneficiaryId;
    BeneficiaryScreen(String beneficiaryId){
        this.beneficiaryId = beneficiaryId;
    }

    private VBox mainLayout = new VBox(10);
    private BorderPane contentPane = new BorderPane();

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage primaryStage) {
        Image logo = new Image("/icon.png");
        mainLayout.setPadding(new Insets(10));
        mainLayout.setStyle("-fx-background-color: #A5D6A7");

        HBox topMenu = new HBox(10);
        topMenu.setAlignment(Pos.CENTER);
        Label idLabel = new Label("Beneficiary Id: " + beneficiaryId);
        idLabel.setStyle("-fx-background-color: #E27D60; -fx-text-fill: white; " +
                "-fx-font-size: 16px; -fx-font-family: 'Roboto'; -fx-font-weight: bold; " +
                "-fx-padding: 10px 20px; -fx-border-radius: 15px; -fx-background-radius: 15px;");
        Button placeOrderBtn = Helper.createStyledButton("Place order");
        Button viewOrderBtn = Helper.createStyledButton("View order");
        Button modifyOrderBtn = Helper.createStyledButton("Modify/Cancel order");
        Button exitBtn = Helper.createStyledButton("Exit");

        topMenu.getChildren().addAll(idLabel, placeOrderBtn, viewOrderBtn, modifyOrderBtn, exitBtn);
        mainLayout.getChildren().addAll(topMenu, contentPane);

        placeOrderBtn.setOnAction(e -> showPlaceOrder());
        viewOrderBtn.setOnAction(e -> showViewOrders());
        modifyOrderBtn.setOnAction(e -> showModifyOrders());
        exitBtn.setOnAction(e -> primaryStage.close());

        Scene scene = new Scene(mainLayout, 600, 500);
        primaryStage.setTitle("Beneficiary Screen");
        primaryStage.setScene(scene);
        primaryStage.setWidth(800);
        primaryStage.setHeight(500);
        primaryStage.setResizable(false);
        primaryStage.getIcons().add(logo);
        primaryStage.show();
    }

    private boolean deductStock(Connection con, String productName) throws SQLException {
        PreparedStatement check = con.prepareStatement("SELECT stock_quantity FROM product WHERE name = ?");
        check.setString(1, productName);
        ResultSet rs = check.executeQuery();

        if (rs.next()) {
            int stock = rs.getInt("stock_quantity");
            if (stock > 0) {
                PreparedStatement update = con.prepareStatement("UPDATE product SET stock_quantity = stock_quantity - 1 WHERE name = ?");
                update.setString(1, productName);
                update.executeUpdate();
                return true;
            }
        }
        return false;
    }

    private void showPlaceOrder() {
        VBox placeOrderBox = new VBox(10);
        placeOrderBox.setPadding(new Insets(10));

        Label label = new Label("Select items to order:");

        CheckBox croissant = new CheckBox("Croissant");
        CheckBox pancake = new CheckBox("Pancake");
        CheckBox meatpie = new CheckBox("Meatpie");
        CheckBox fishroll = new CheckBox("Fishroll");
        CheckBox samosa = new CheckBox("Samosa");
        CheckBox coke = new CheckBox("Coke");
        CheckBox pepsi = new CheckBox("Pepsi");
        CheckBox coffee = new CheckBox("Coffee");
        CheckBox tea = new CheckBox("Tea");

        Button submitOrderBtn = Helper.createStyledButton("Submit order");
        Label statusLabel = new Label();

        submitOrderBtn.setOnAction(e -> {
            StringBuilder orderItems = new StringBuilder();

            try (Connection con = DatabaseConnection.getConnection()) {
                con.setAutoCommit(false);

                if (croissant.isSelected()) {
                    if (deductStock(con, "Croissant")) orderItems.append("Croissant,");
                    else { statusLabel.setText("Croissant is out of stock."); con.rollback(); return; }
                }
                if (pancake.isSelected()) {
                    if (deductStock(con, "Pancake")) orderItems.append("Pancake,");
                    else { statusLabel.setText("Pancake is out of stock."); con.rollback(); return; }
                }
                if (meatpie.isSelected()) {
                    if (deductStock(con, "Meatpie")) orderItems.append("Meatpie,");
                    else { statusLabel.setText("Meatpie is out of stock."); con.rollback(); return; }
                }
                if (fishroll.isSelected()) {
                    if (deductStock(con, "Fishroll")) orderItems.append("Fishroll,");
                    else { statusLabel.setText("Fishroll is out of stock."); con.rollback(); return; }
                }
                if (samosa.isSelected()) {
                    if (deductStock(con, "Samosa")) orderItems.append("Samosa,");
                    else { statusLabel.setText("Samosa is out of stock."); con.rollback(); return; }
                }
                if (coke.isSelected()) {
                    if (deductStock(con, "Coke")) orderItems.append("Coke,");
                    else { statusLabel.setText("Coke is out of stock."); con.rollback(); return; }
                }
                if (pepsi.isSelected()) {
                    if (deductStock(con, "Pepsi")) orderItems.append("Pepsi,");
                    else { statusLabel.setText("Pepsi is out of stock."); con.rollback(); return; }
                }
                if (coffee.isSelected()) {
                    if (deductStock(con, "Coffee")) orderItems.append("Coffee,");
                    else { statusLabel.setText("Coffee is out of stock."); con.rollback(); return; }
                }
                if (tea.isSelected()) {
                    if (deductStock(con, "Tea")) orderItems.append("Tea,");
                    else { statusLabel.setText("Tea is out of stock."); con.rollback(); return; }
                }

                if (orderItems.length() > 0) {
                    String items = orderItems.substring(0, orderItems.length() - 1);

                    PreparedStatement insertOrder = con.prepareStatement(
                            "INSERT INTO orders (beneficiary_id, product_name, status) VALUES (?, ?, ?)"
                    );
                    insertOrder.setString(1, beneficiaryId);
                    insertOrder.setString(2, items);
                    insertOrder.setString(3, "Not Collected");
                    insertOrder.executeUpdate();

                    con.commit();
                    statusLabel.setText("Order placed successfully!");
                } else {
                    statusLabel.setText("Please select at least one item.");
                    con.rollback();
                }
            } catch (Exception ex) {
                statusLabel.setText("Failed to place order.");
                ex.printStackTrace();
            }
        });

        placeOrderBox.getChildren().addAll(
                label, croissant, pancake, meatpie, fishroll,
                samosa, coke, pepsi, coffee, tea,
                submitOrderBtn, statusLabel
        );

        contentPane.setCenter(placeOrderBox);
    }


    private void showViewOrders() {
        VBox viewBox = new VBox(10);
        viewBox.setPadding(new Insets(10));

        Label label = new Label("Your Orders:");
        TextArea orderArea = new TextArea();
        orderArea.setEditable(false);

        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM orders WHERE beneficiary_id = ?";
            PreparedStatement ps = con.prepareStatement(sql);
            ps.setString(1, beneficiaryId);

            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                String itemLine = "Order ID: " + rs.getInt("order_id") +
                        ", Items: " + rs.getString("product_name") +
                        ", Status: " + rs.getString("status") + "\n";
                orderArea.appendText(itemLine);
            }
        } catch (Exception e) {
            orderArea.setText("Failed to load orders.");
            e.printStackTrace();
        }

        viewBox.getChildren().addAll(label, orderArea);
        contentPane.setCenter(viewBox);
    }

    private void showModifyOrders() {
        VBox modifyBox = new VBox(10);
        modifyBox.setPadding(new Insets(10));

        Label idLabel = new Label("Enter Order ID to modify or cancel:");
        TextField orderIdField = new TextField();
        Button cancelButton = Helper.createStyledButton("Cancel order");
        Button markCollectedButton = Helper.createStyledButton("Mark as Collected");
        Label statusLabel = new Label();

        cancelButton.setOnAction(e -> {
            int orderId = Integer.parseInt(orderIdField.getText());
            try (Connection con = DatabaseConnection.getConnection()) {
                String sql = "DELETE FROM orders WHERE order_id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, orderId);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    statusLabel.setText("Order canceled successfully.");
                } else {
                    statusLabel.setText("Order not found.");
                }
            } catch (Exception ex) {
                statusLabel.setText("Error canceling order.");
                ex.printStackTrace();
            }
        });

        markCollectedButton.setOnAction(e -> {
            int orderId = Integer.parseInt(orderIdField.getText());
            try (Connection con = DatabaseConnection.getConnection()) {
                String sql = "UPDATE orders SET status = 'Collected' WHERE order_id = ?";
                PreparedStatement ps = con.prepareStatement(sql);
                ps.setInt(1, orderId);
                int rows = ps.executeUpdate();
                if (rows > 0) {
                    statusLabel.setText("Order marked as collected.");
                } else {
                    statusLabel.setText("Order not found.");
                }
            } catch (Exception ex) {
                statusLabel.setText("Error updating order.");
                ex.printStackTrace();
            }
        });

        modifyBox.getChildren().addAll(idLabel, orderIdField, cancelButton, markCollectedButton, statusLabel);
        contentPane.setCenter(modifyBox);
    }
}
