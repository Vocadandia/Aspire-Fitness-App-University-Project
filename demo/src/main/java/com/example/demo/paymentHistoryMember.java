package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.sql.*;
import javafx.scene.control.ScrollPane;

public class paymentHistoryMember {

    private String username;
    private Stage stage;

    // Constructor
    public paymentHistoryMember(String username, Stage stage) {
        this.username = username;
        this.stage = stage;
    }

    public Scene getScene() {

        // Layout
        VBox payHisVBox = new VBox(10);
        payHisVBox.setAlignment(Pos.CENTER);

        // Buttons
        Button displayPayments = new Button("View Payment History");
        displayPayments.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        Label recordedPaymentLabel = new Label("Your payment history will appear here");
        recordedPaymentLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        recordedPaymentLabel.setAlignment(Pos.CENTER);
        recordedPaymentLabel.setMaxWidth(Double.MAX_VALUE);
        recordedPaymentLabel.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);
        recordedPaymentLabel.setWrapText(true);
        recordedPaymentLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        displayPayments.setOnAction(e -> loadPayments(recordedPaymentLabel));

        Button goBack = new Button("← Go Back");
        goBack.setAlignment(Pos.CENTER);
        goBack.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        goBack.setTextFill(Color.BLACK);
        goBack.setPrefWidth(140);
        goBack.setPrefHeight(25);
        goBack.setTranslateX(-175);
        goBack.setTranslateY(-175);
        goBack.setOnAction(e -> {

            memberDashboard dashboard = new memberDashboard(stage, username);
            stage.setScene(dashboard.getScene());
            stage.setTitle("Member Dashboard");
            stage.setResizable(false);

        });

        // Scrollable label
        ScrollPane scrollPanePayment = new ScrollPane(recordedPaymentLabel);
        scrollPanePayment.setPrefSize(400, 400);
        scrollPanePayment.setFitToWidth(true);

        // Labels
        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setTranslateY(690);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setTranslateY(-170);

        payHisVBox.getChildren().addAll(RedLabel1, RedLabel2, goBack, displayPayments, scrollPanePayment);

        return new Scene(payHisVBox, 500, 850);
    }

    private void loadPayments(Label label) {
        try (Connection conn = Database.connect()) {

            String sql = """
                SELECT payment_type, item_name, amount, payment_date
                FROM recorded_payments
                WHERE username = ?
                ORDER BY payment_date DESC
                """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();

            StringBuilder payments = new StringBuilder("Payment History:\n\n");

            while (rs.next()) {
                payments.append(rs.getString("payment_type"))
                        .append(" - ")
                        .append(rs.getString("item_name"))
                        .append(" - $")
                        .append(rs.getInt("amount"))
                        .append(" - ")
                        .append(rs.getString("payment_date"))
                        .append("\n");
            }

            label.setText(payments.toString());

        } catch (SQLException e) {
            label.setText("Error loading payments");
        }
    }
}
