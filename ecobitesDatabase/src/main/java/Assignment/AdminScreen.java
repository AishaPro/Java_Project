package Assignment;

import javafx.application.Application;
import javafx.application.Platform;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.image.Image;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.stage.Stage;

import java.sql.*;

public class AdminScreen extends Application {
    private String adminId;
    AdminScreen(String adminId) {
        this.adminId = adminId;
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
        Label idLabel = new Label("Admin Id: " + adminId);
        idLabel.setStyle("-fx-background-color: #E27D60; -fx-text-fill: white; " +
                "-fx-font-size: 16px; -fx-font-family: 'Roboto'; -fx-font-weight: bold; " +
                "-fx-padding: 10px 20px; -fx-border-radius: 15px; -fx-background-radius: 15px;");
        Button updateProductsBtn = Helper.createStyledButton("Update products");
        Button viewOrderBtn = Helper.createStyledButton("View orders");
        Button manageWastesBtn = Helper.createStyledButton("Manage wastes");
        Button reportsDashboardBtn = Helper.createStyledButton("Generate reports");
        Button exitBtn = Helper.createStyledButton("Exit");

        topMenu.getChildren().addAll(idLabel, updateProductsBtn, viewOrderBtn, manageWastesBtn, reportsDashboardBtn, exitBtn);
        mainLayout.getChildren().addAll(topMenu, contentPane);

        updateProductsBtn.setOnAction(e -> updateProducts());
        viewOrderBtn.setOnAction(e -> viewOrders());
        manageWastesBtn.setOnAction(e -> manageWastes());
        reportsDashboardBtn.setOnAction(e-> reportDashboard());
        exitBtn.setOnAction(e -> primaryStage.close());

        Scene scene = new Scene(mainLayout, 600, 500);
        primaryStage.setTitle("Beneficiary Screen");
        primaryStage.setScene(scene);
        primaryStage.setWidth(1000);
        primaryStage.setHeight(500);
        primaryStage.setResizable(false);
        primaryStage.getIcons().add(logo);
        primaryStage.show();
    }

    public void viewOrders(){
        VBox viewBox = new VBox(10);
        viewBox.setPadding(new Insets(10));

        Label label = new Label("Available Orders:");
        TextArea orderArea = new TextArea();
        orderArea.setEditable(false);

        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM orders";
            PreparedStatement ps = con.prepareStatement(sql);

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

    public void updateProducts() {
        VBox updateBox = new VBox(10);
        updateBox.setPadding(new Insets(10));

        Label titleLabel = new Label("Manage Product Stock Levels");
        titleLabel.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        VBox productList = new VBox(10);

        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "SELECT * FROM product";
            PreparedStatement ps = con.prepareStatement(sql);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int productId = rs.getInt("product_id");
                String name = rs.getString("name");
                int stock = rs.getInt("stock_quantity");

                Label nameLabel = new Label(name + " (Current stock: " + stock + ")");
                if (stock < 10) {
                    nameLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                }
                TextField stockField = new TextField();
                stockField.setPromptText("Enter quantity to add");

                Button addBtn = new Button("Add");
                addBtn.setOnAction(e -> {
                    String quantityText = stockField.getText();
                    if (quantityText.isEmpty()) {
                        nameLabel.setText("Please enter a quantity for " + name);
                        return;
                    }

                    try {
                        int quantityToAdd = Integer.parseInt(quantityText);
                        String updateSql = "UPDATE product SET stock_quantity = stock_quantity + ? WHERE product_id = ?";
                        try (PreparedStatement updateStmt = con.prepareStatement(updateSql)) {
                            updateStmt.setInt(1, quantityToAdd);
                            updateStmt.setInt(2, productId);
                            int rowsAffected = updateStmt.executeUpdate();

                            if (rowsAffected > 0) {
                                nameLabel.setText(name + " (Updated with " + quantityToAdd + " more items!)");
                            } else {
                                nameLabel.setText("Failed to update " + name);
                            }
                        }
                    } catch (NumberFormatException ex) {
                        nameLabel.setText("Invalid quantity for " + name);
                    } catch (SQLException ex) {
                        nameLabel.setText("Error updating stock for " + name);
                    }
                    // Refresh the product list after update
                    refreshProductList();
                });

                Button clearBtn = Helper.createStyledButton("Clear");
                clearBtn.setOnAction(e -> {
                    String clearSql = "UPDATE product SET stock_quantity = 0 WHERE product_id = ?";
                    try (PreparedStatement clearStmt = con.prepareStatement(clearSql)) {
                        clearStmt.setInt(1, productId);
                        int rowsAffected = clearStmt.executeUpdate();

                        if (rowsAffected > 0) {
                            nameLabel.setText(name + " (Stock cleared!)");
                        } else {
                            nameLabel.setText("Failed to clear stock for " + name);
                        }
                    } catch (SQLException ex) {
                        nameLabel.setText("Error clearing stock for " + name);
                    }
                    // Refresh the product list after clearing stock
                    refreshProductList();
                });

                HBox row = new HBox(10, nameLabel, stockField, addBtn, clearBtn);
                row.setAlignment(Pos.CENTER_LEFT);
                productList.getChildren().add(row);
            }
        } catch (Exception e) {
            e.printStackTrace();
            productList.getChildren().add(new Label("Failed to load products."));
        }

        // Wrap the product list in a ScrollPane and set it as the content
        ScrollPane scrollPane = new ScrollPane(productList);
        scrollPane.setFitToWidth(true);
        updateBox.getChildren().addAll(titleLabel, scrollPane);
        contentPane.setCenter(updateBox);
    }

    private void refreshProductList() {
        // Clear current content and reload products with updated stock
        contentPane.setCenter(new VBox()); // Clear current content
        updateProducts(); // Reload the products
    }




    private void manageWastes() {
        VBox wasteBox = new VBox(15);
        wasteBox.setPadding(new Insets(15));
        wasteBox.setAlignment(Pos.CENTER);

        Label title = new Label("Log Wastes for Today");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        TextField productName = new TextField();
        productName.setPromptText("Enter product name wasted");

        TextField quantityField = new TextField();
        quantityField.setPromptText("Enter quantity wasted");

        TextField reasonField = new TextField();
        reasonField.setPromptText("Enter reason for waste");

        Button submitBtn = Helper.createStyledButton("Submit Waste");

        Label statusLabel = new Label();

        submitBtn.setOnAction(e -> {
            String productname = productName.getText();
            String reason = reasonField.getText();
            String quantity = quantityField.getText();

            if (productName == null || reason.isEmpty() || quantity.isEmpty()) {
                statusLabel.setText("Please fill in all fields.");
                return;
            }

            try {
                int qty = Integer.parseInt(quantity);

                try (Connection con = DatabaseConnection.getConnection()) {
                    String insertSql = "INSERT INTO waste (quantity, reason, product_name) VALUES (?, ?, ?)";
                    PreparedStatement insertStmt = con.prepareStatement(insertSql);
                    insertStmt.setInt(1, qty);
                    insertStmt.setString(2, reason);
                    insertStmt.setString(3, productname);

                    insertStmt.executeUpdate();
                    statusLabel.setText("Waste logged successfully!");

                    productName.clear();
                    quantityField.clear();
                    reasonField.clear();
                }
            } catch (NumberFormatException ex) {
                statusLabel.setText("Quantity must be a number.");
            } catch (SQLException | ClassNotFoundException ex) {
                ex.printStackTrace();
                statusLabel.setText("Database error.");
            }
        });

        wasteBox.getChildren().addAll(title, productName, quantityField, reasonField, submitBtn, statusLabel);
        contentPane.setCenter(wasteBox);
    }

    public void reportDashboard(){
        VBox reportDash = new VBox(15);
        reportDash.setPadding(new Insets(15));
        reportDash.setAlignment(Pos.CENTER);

        Label title = new Label("What report do you want to generate?");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Label title2 = new Label("Please choose an option:");
        title2.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");

        Button salesReport = Helper.createStyledButton("Daily sales report");
        Button inventoryReport = Helper.createStyledButton("Inventory report");
        Button wasteReport = Helper.createStyledButton("Wastes report");
        Button topSellerReport = Helper.createStyledButton("Daily top seller report");

        salesReport.setOnAction(actionEvent -> {generateDailySalesReport();});
        inventoryReport.setOnAction(e-> generateInventoryStatusReport());
        wasteReport.setOnAction(actionEvent -> {generateDailyWasteReport();});
        topSellerReport.setOnAction(actionEvent -> {
            generateTopSellerReport();});

        VBox reportVbox = new VBox(10);
        reportVbox.getChildren().addAll(salesReport, inventoryReport, wasteReport, topSellerReport);
        reportDash.getChildren().addAll(title, title2, reportVbox);
        contentPane.setCenter(reportDash);
    }

    private void generateDailySalesReport() {
        VBox dailySales = new VBox(15);
        dailySales.setPadding(new Insets(15));
        dailySales.setAlignment(Pos.CENTER);

        Label title = new Label("Daily sales reports");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "SELECT COUNT(*) AS total_orders, SUM(price) AS total_revenue FROM orders WHERE DATE(order_date) = CURDATE()";
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                int totalOrders = rs.getInt("total_orders");
                double totalRevenue = rs.getDouble("total_revenue");

                Label totOrd = new Label("Today's Sales: " + totalOrders + " orders");
                Label rev = new Label("Total Revenue: £" + totalRevenue);
                dailySales.getChildren().addAll(totOrd, rev);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        contentPane.setCenter(dailySales);
    }

    private void generateInventoryStatusReport() {
        VBox inventoryReports = new VBox(15);
        inventoryReports.setPadding(new Insets(15));
        inventoryReports.setAlignment(Pos.CENTER);

        Label title = new Label("Inventory reports");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = "SELECT name, stock_quantity FROM product";
            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            while (rs.next()) {
                String name = rs.getString("name");
                int stock = rs.getInt("stock_quantity");

                String status = stock < 10 ? "LOW STOCK" : "OK";
                Label dis = new Label(name + " - " + stock + " units (" + status + ")");
                inventoryReports.getChildren().addAll(dis);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        contentPane.setCenter(inventoryReports);
    }

    private void generateDailyWasteReport(){
        VBox dailyWastes = new VBox(15);
        dailyWastes.setPadding(new Insets(15));
        dailyWastes.setAlignment(Pos.CENTER);

        Label title = new Label("Waste reports");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        try (Connection conn = DatabaseConnection.getConnection()){
            String query = "Select waste_id, product_name, quantity, waste_date, reason from waste";
            PreparedStatement ps = conn.prepareStatement(query);
            ResultSet rs = ps.executeQuery();

            while (rs.next()) {
                int wasteId = rs.getInt("waste_id");
                String productName = rs.getString("product_name");
                int qty = rs.getInt("quantity");
                String date = rs.getString("waste_date");
                String reason = rs.getString("reason");

                Label prod = new Label("Waste - " + productName + ": " + qty + " units (Reason: " + reason + ")");
                Label dates = new Label("Date: " + date + "\n");
                dailyWastes.getChildren().addAll(prod, dates);
            }
        }
        catch (SQLException | ClassNotFoundException e){
            e.printStackTrace();
        }
        contentPane.setCenter(dailyWastes);
    }
    private void generateTopSellerReport() {
        VBox topSeller = new VBox(15);
        topSeller.setPadding(new Insets(15));
        topSeller.setAlignment(Pos.CENTER);

        Label title = new Label("Top sellers reports");
        title.setStyle("-fx-font-size: 18px; -fx-font-weight: bold;");
        try (Connection con = DatabaseConnection.getConnection()) {
            String sql = """
            SELECT product_name, SUM(quantity) AS total_sold
            FROM orders
            WHERE DATE(order_date) = CURDATE()
            GROUP BY product_name
            ORDER BY total_sold DESC
            LIMIT 3
        """;

            PreparedStatement stmt = con.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            System.out.println("Top Selling Products Today:");
            while (rs.next()) {
                String product = rs.getString("product_name");
                int sold = rs.getInt("total_sold");
                Label prod= new Label("Product: "+product);
                Label sales = new Label("Sales record: "+sold);
                topSeller.getChildren().addAll(prod,sales);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        contentPane.setCenter(topSeller);
    }

}
