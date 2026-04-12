package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.sql.*;

public class editDatabaseAdmin {

    private Stage stage;
    private String username;

    public editDatabaseAdmin(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public Scene getScene() {

        VBox editDatabaseVBox = new VBox(10);
        editDatabaseVBox.setAlignment(Pos.CENTER);

        Label title = new Label("Edit Database");
        title.setAlignment(Pos.CENTER);
        title.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        title.setTextFill(Color.BLACK);
        title.setPrefWidth(220);
        title.setPrefHeight(25);

        // Text Fields
        TextField usernameField = new TextField();
        usernameField.setPromptText("Enter username");

        TextField balanceField = new TextField();
        balanceField.setPromptText("New balance");

        TextField membershipField = new TextField();
        membershipField.setPromptText("New membership");

        Button updateBalance = new Button("Update Balance");
        updateBalance.setAlignment(Pos.CENTER);
        updateBalance.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        updateBalance.setTextFill(Color.BLACK);
        updateBalance.setPrefWidth(220);
        updateBalance.setPrefHeight(25);

        Button updateMembership = new Button("Update Membership");
        updateMembership.setAlignment(Pos.CENTER);
        updateMembership.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        updateMembership.setTextFill(Color.BLACK);
        updateMembership.setPrefWidth(220);
        updateMembership.setPrefHeight(25);

        Button deleteUser = new Button("Delete User");
        deleteUser.setAlignment(Pos.CENTER);
        deleteUser.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        deleteUser.setTextFill(Color.BLACK);
        deleteUser.setPrefWidth(220);
        deleteUser.setPrefHeight(25);

        Label resultLabel = new Label("Results");
        resultLabel.setAlignment(Pos.CENTER);
        resultLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        resultLabel.setTextFill(Color.BLACK);
        resultLabel.setPrefWidth(220);
        resultLabel.setPrefHeight(45);

        Button goBack = new Button("← Go Back");
        goBack.setAlignment(Pos.CENTER);
        goBack.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        goBack.setTextFill(Color.BLACK);
        goBack.setPrefWidth(140);
        goBack.setPrefHeight(25);
        goBack.setTranslateX(-175);
        goBack.setTranslateY(-585);
        goBack.setOnAction(e -> {

            adminDashboard adminDash = new adminDashboard(stage, username);
            stage.setScene(adminDash.getScene());
            stage.setTitle("Admin Dashboard");
            stage.setResizable(false);

        });

        updateMembership.setOnAction(e -> {
            try (Connection conn = Database.connect()) {

                String sql = "UPDATE users SET membership = ? WHERE username = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, membershipField.getText());
                stmt.setString(2, usernameField.getText());

                int rows = stmt.executeUpdate();

                resultLabel.setText(rows > 0 ? "Membership updated" : "User not found");

            } catch (SQLException ex) {
                resultLabel.setText("Database error");
            }
        });

        deleteUser.setOnAction(e -> {
            try (Connection conn = Database.connect()) {

                String sql = "DELETE FROM users WHERE username = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, usernameField.getText());

                int rows = stmt.executeUpdate();

                resultLabel.setText(rows > 0 ? "User deleted" : "User not found");

            } catch (SQLException ex) {
                resultLabel.setText("Database error");
            }
        });


        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setTranslateY(647);
        RedLabel1.setMaxWidth(Double.MAX_VALUE);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setTranslateY(-213);
        RedLabel2.setMaxWidth(Double.MAX_VALUE);

        editDatabaseVBox.getChildren().addAll(RedLabel1, RedLabel2, title, usernameField, balanceField, membershipField, updateBalance, updateMembership, deleteUser, resultLabel, goBack);

        return new Scene(editDatabaseVBox, 500, 850);
    }
}