package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.control.Alert;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;


public class membership {

    private Stage stage;
    private String username;

    // Stored user data
    private boolean isInMembership = false;
    String currentMembership = "None";
    int balance = 0;

    // Membership prices
    private final int BRONZE_PRICE = 30;
    private final int SILVER_PRICE = 55;
    private final int GOLD_PRICE = 90;

    public membership(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public Scene getScene() {

        VBox paymentBox = new VBox(15);
        paymentBox.setAlignment(Pos.CENTER);


        // Database
        try (Connection conn = Database.connect()) {
            String sql = "SELECT balance, membership FROM users WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();

            if (rs.next()) {
                balance = rs.getInt("balance");
                currentMembership = rs.getString("membership");
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Labels
        Label balanceLabel = new Label("Balance: $" + balance);
        balanceLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");

        Label membershipLabel = new Label("Membership: " + currentMembership);
        membershipLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");

        Label redLabel1 = new Label("ASPIRE FITNESS");
        redLabel1.setTextFill(Color.BLACK);
        redLabel1.setAlignment(Pos.CENTER);
        redLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        redLabel1.setPrefWidth(500);
        redLabel1.setPrefHeight(65);
        redLabel1.setTranslateY(252);

        Label redLabel2 = new Label("ASPIRE FITNESS");
        redLabel2.setTextFill(Color.BLACK);
        redLabel2.setAlignment(Pos.CENTER);
        redLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        redLabel2.setPrefWidth(500);
        redLabel2.setPrefHeight(65);
        redLabel2.setTranslateY(-613);

        // Buttons
        Button bronzeBtn = new Button("Bronze Membership ($30)");
        bronzeBtn.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");

        Button silverBtn = new Button("Silver Membership ($55)");
        silverBtn.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");

        Button goldBtn = new Button("Gold Membership ($90");
        goldBtn.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");

        Button cancelBtn = new Button("Cancel Membership");
        cancelBtn.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");

        Button goBack = new Button("← Go Back");
        goBack.setAlignment(Pos.CENTER);
        goBack.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        goBack.setTextFill(Color.BLACK);
        goBack.setPrefWidth(140);
        goBack.setPrefHeight(25);
        goBack.setTranslateX(-175);
        goBack.setTranslateY(-100);
        goBack.setOnAction(e -> {

            memberDashboard dashboard = new memberDashboard(stage, username);
            stage.setScene(dashboard.getScene());
            stage.setTitle("Member Dashboard");
            stage.setResizable(false);

        });

        // Buy logic
        bronzeBtn.setOnAction(e -> purchaseMembership("Bronze", BRONZE_PRICE, balanceLabel, membershipLabel));
        silverBtn.setOnAction(e -> purchaseMembership("Silver", SILVER_PRICE, balanceLabel, membershipLabel));
        goldBtn.setOnAction(e -> purchaseMembership("Gold", GOLD_PRICE, balanceLabel, membershipLabel));

        // Cancel logic
        cancelBtn.setOnAction(e -> {

            try (Connection conn = Database.connect()) {

                String sql = "UPDATE users SET membership = 'None' WHERE username = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, username);
                stmt.executeUpdate();

                membershipLabel.setText("Membership: None");

                showInfo("Membership Cancelled");
            } catch (SQLException ex) {
                showError("Database error: " + ex.getMessage());
            }
        });

        paymentBox.getChildren().addAll(goBack, membershipLabel, bronzeBtn, silverBtn, goldBtn, cancelBtn, redLabel1, redLabel2);

        return new Scene(paymentBox, 500, 850);
    }

    // Main purchase method
    private void purchaseMembership(String type, int price, Label balanceLabel, Label membershipLabel) {

        // Database Integration
        try (Connection conn = Database.connect()) {
            String sql = "SELECT balance, membership FROM users WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();

            if (!rs.next()) {
                showError("User not found");
                return;
            }

            int balance = rs.getInt("balance");
            String currentMembership = rs.getString("membership");

            if (!currentMembership.equalsIgnoreCase("None")) {
                showError("You already have a membership");
                return;
            }

            if (balance < price) {
                showError("Insufficient balance");
                return;
            }

            String updateSql = "UPDATE users SET balance = ?, membership = ? WHERE username = ?";
            PreparedStatement updateStmt = conn.prepareStatement(updateSql);

            updateStmt.setInt(1, balance - price);
            updateStmt.setString(2, type);
            updateStmt.setString(3, username);

            updateStmt.executeUpdate();
            recordPayment(conn, username, "MEMBERSHIP", type, price);

            balanceLabel.setText("Balance: $" + (balance - price));
            membershipLabel.setText("Membership: " + type);

            showInfo(type + " membership purchased!");
        } catch (SQLException e) {
            showError("Database error: " + e.getMessage());
        }

    }

    private void recordPayment(Connection conn, String username, String type, String item, int amount) {
        try {
            String sql = """
                INSERT INTO recorded_payments (username, payment_type, item_name, amount)
                VALUES (?, ?, ?, ?)
                """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, type);
            stmt.setString(3, item);
            stmt.setInt(4, amount);

            stmt.executeUpdate();

        } catch (SQLException e) {
            showError("Payment logging failed: " + e.getMessage());
        }
    }

    // Error popup
    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setContentText(msg);
        alert.showAndWait();
    }

    // Success popup
    private void showInfo(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle("Success");
        alert.setContentText(msg);
        alert.showAndWait();
    }


}
