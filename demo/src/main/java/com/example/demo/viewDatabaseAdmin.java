package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import java.sql.*;

public class viewDatabaseAdmin {

    private Stage stage;
    private String username;

    // Constructor to store stage from Main.java
    public viewDatabaseAdmin(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public Scene getScene() {

        //Layout
        VBox viewDatabaseVBox = new VBox(10);
        viewDatabaseVBox.setAlignment(Pos.TOP_CENTER);
        VBox centeredContent = new VBox(10);
        centeredContent.setAlignment(Pos.TOP_CENTER);

        //Labels
        Label databaseLabel = new Label("Aspire Fitness Database");
        databaseLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");

        Label dataDisplay = new Label("Click button to load data.");
        dataDisplay.setWrapText(true);
        dataDisplay.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        dataDisplay.setAlignment(Pos.CENTER);

        ScrollPane dataDisplayScrollPane = new ScrollPane(dataDisplay);
        dataDisplayScrollPane.setPrefSize(350, 350);
        dataDisplayScrollPane.setFitToWidth(true);

        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setTranslateY(0);
        RedLabel1.setMaxWidth(Double.MAX_VALUE);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setTranslateY(75);
        RedLabel2.setMaxWidth(Double.MAX_VALUE);

        BorderPane viewDatabaseBorderPane = new BorderPane();
        viewDatabaseBorderPane.setTop(RedLabel1);
        viewDatabaseBorderPane.setBottom(RedLabel2);

        //Buttons
        Button loadData = new Button("View All Data");
        loadData.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        loadData.setOnAction(e -> {

            loadUsers(dataDisplay);

        });

        Button viewPayments = new Button("View All Member Payments");
        viewPayments.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        viewPayments.setOnAction(e -> {

            loadPayments(dataDisplay);

        });

        Button userManagement = new Button("View Only Users");
        userManagement.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        userManagement.setOnAction(e -> {

            userManagementAdmin userPage = new userManagementAdmin(stage, username);
            stage.setScene(userPage.getScene());
            stage.setTitle("View Users");
            stage.setResizable(false);

        });

        Button editDatabase = new Button("Edit Database");
        editDatabase.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        editDatabase.setOnAction(e -> {

            editDatabaseAdmin editPage = new editDatabaseAdmin(stage, username);
            stage.setScene(editPage.getScene());
            stage.setTitle("Edit Database Page");
            stage.setResizable(false);

        });



        viewDatabaseVBox.getChildren().addAll(RedLabel1, centeredContent, RedLabel2);
        centeredContent.getChildren().addAll(databaseLabel, loadData, viewPayments, dataDisplayScrollPane, userManagement, editDatabase);

        return new Scene(viewDatabaseVBox, 500, 850);

    }

    private void loadUsers(Label label) {
        try (Connection conn = Database.connect()) {

            String sql = "SELECT username, balance, membership FROM users";
            PreparedStatement stmt = conn.prepareStatement(sql);

            ResultSet rs = stmt.executeQuery();

            StringBuilder sb = new StringBuilder("USERS:\n\n");

            while (rs.next()) {
                sb.append("User: ").append(rs.getString("username"))
                        .append(" | Balance: $").append(rs.getInt("balance"))
                        .append(" | Membership: ").append(rs.getString("membership"))
                        .append("\n");
            }

            label.setText(sb.toString());
        } catch (SQLException e) {
            label.setText("Error loading users");
        }
    }

    private void loadPayments(Label label) {
        try (Connection conn = Database.connect()) {

            String sql = """
                    SELECT username, payment_type, item_name, amount, payment_date
                    FROM recorded_payments
                    ORDER BY payment_date DESC
                    """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            ResultSet rs = stmt.executeQuery();

            StringBuilder sb = new StringBuilder("PAYMENTS:\n\n");

            while (rs.next()) {
                sb.append(rs.getString("username")).append(" | ")
                        .append(rs.getString("payment_type")).append(" | ")
                        .append(rs.getString("item_name")).append(" | $")
                        .append(rs.getInt("amount")).append(" | ")
                        .append(rs.getString("payment_date"))
                        .append("\n");
            }

            label.setText(sb.toString());

        } catch (SQLException e) {
            label.setText("Error loading payments");
        }
    }
}