package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.control.*;
import javafx.scene.Scene;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.sql.*;

public class userManagementAdmin {

    private Stage stage;
    private String username;

    // Constructor to store stage from Main.java
    public userManagementAdmin(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public Scene getScene() {

        // Layout
        VBox userManageVBOX = new VBox(10);
        userManageVBOX.setAlignment(Pos.CENTER);

        // Labels
        Label displayUsers = new Label("Click to load users");
        displayUsers.setWrapText(true);
        displayUsers.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 15px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        displayUsers.setAlignment(Pos.TOP_CENTER);
        displayUsers.setPrefHeight(400);
        displayUsers.setPrefWidth(400);

        ScrollPane displayUserScrollPane = new ScrollPane(displayUsers);
        displayUserScrollPane.setPrefSize(400, 400);
        displayUserScrollPane.setFitToWidth(true);
        displayUsers.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        displayUsers.setAlignment(Pos.CENTER);
        displayUsers.setMaxWidth(Double.MAX_VALUE);
        displayUsers.setTextAlignment(javafx.scene.text.TextAlignment.CENTER);


        Button loadUsers = new Button("View Users");
        loadUsers.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        loadUsers.setAlignment(Pos.CENTER);
        loadUsers.setPrefHeight(25);
        loadUsers.setPrefWidth(140);
        loadUsers.setOnAction(e -> {

            try (Connection conn = Database.connect()) {

                String sql = "SELECT username, balance, membership FROM users";
                PreparedStatement stmt = conn.prepareStatement(sql);
                ResultSet rs = stmt.executeQuery();

                StringBuilder sb = new StringBuilder("USERS:\n\n");

                while (rs.next()) {
                    sb.append(rs.getString("username"))
                            .append(" | Balance: $")
                            .append(rs.getInt("balance"))
                            .append(" | ")
                            .append(rs.getString("membership"))
                            .append("\n");
                }

                displayUsers.setText(sb.toString());

            } catch (SQLException ex) {
                displayUsers.setText("Error loading users");
            }
        });

        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setMaxWidth(Double.MAX_VALUE);
        RedLabel1.setTranslateY(690);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setMaxWidth(Double.MAX_VALUE);
        RedLabel2.setTranslateY(-170);

        // Buttons
        Button goBack = new Button("← Go Back");
        goBack.setAlignment(Pos.CENTER);
        goBack.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        goBack.setTextFill(Color.BLACK);
        goBack.setPrefWidth(140);
        goBack.setPrefHeight(25);
        goBack.setOnAction(e -> {

            adminDashboard adminDash = new adminDashboard(stage, username);
            stage.setScene(adminDash.getScene());
            stage.setTitle("Admin Dashboard");
            stage.setResizable(false);

        });


        userManageVBOX.getChildren().addAll(RedLabel1, RedLabel2, loadUsers, displayUserScrollPane, goBack);

        return new Scene(userManageVBOX, 500, 850);
    }
}