package com.example.demo;

import javafx.application.Application;
import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.control.ContentDisplay;
import javafx.scene.control.Alert;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;



public class Main extends Application {
    @Override
    public void start(Stage stage) {

        // Program Icon
        Image logo = new Image(getClass().getResourceAsStream("/icon.png"));

        // Layout
        VBox mainBox = new VBox(20); // Vertical Plane
        mainBox.setAlignment(Pos.TOP_CENTER);

        // Scenes
        Scene scene = new Scene(mainBox, 500, 850);

        // Testing database connection
        try (Connection conn = Database.connect()) {
            System.out.println("Connected to database!");
        } catch (SQLException e) {
            e.printStackTrace();
        }

        // Running code once:
        System.out.println(new java.io.File("users.db").getAbsolutePath());


        // Labels
        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setTranslateY(0);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setTranslateY(700);

        Image logoIcon = new Image(getClass().getResourceAsStream("/logoIcon.png"));
        ImageView logoView = new ImageView(logoIcon);
        Label logoImg = new Label("", logoView);
        logoImg.setContentDisplay(ContentDisplay.CENTER);
        logoView.setFitHeight(180);
        logoView.setFitWidth(180);

        // Forms
        TextField username = new TextField(); // Username input form
        username.setPromptText("Username:");
        username.setPrefHeight(75);
        username.setMaxWidth(400);

        TextField password = new TextField(); // Password input form
        password.setPromptText("Password:");
        password.setPrefHeight(75);
        password.setMaxWidth(400);

        // Buttons
        Button registerButton = new Button("Register");
        registerButton.setOnAction(e -> {

            String user = username.getText();
            String pass = password.getText();

            if (user.isEmpty() || pass.isEmpty()) {
                showError("Please enter username and password");
                return;
            }

            try (Connection conn = Database.connect()) {

                //Check if username exists
                String checkSql = "SELECT * FROM users WHERE username = ?";
                PreparedStatement checkStmt = conn.prepareStatement(checkSql);
                checkStmt.setString(1, user);

                ResultSet rs = checkStmt.executeQuery();

                if (rs.next()) {
                    showError("Username already exists.");
                    return;
                }

                // Add new user
                String insertSql = "INSERT INTO users (username, password, role) VALUES (?, ?, ?)";
                PreparedStatement insertStmt = conn.prepareStatement(insertSql);

                insertStmt.setString(1, user);
                insertStmt.setString(2, pass);
                insertStmt.setString(3, "member");

                insertStmt.executeUpdate();

                Alert success = new Alert(Alert.AlertType.INFORMATION);
                success.setTitle("Account created");
                success.setHeaderText(null);
                success.setContentText("Account created! Welcome to Aspire Fitness!");
                success.showAndWait();


            } catch (SQLException ex) {
                showError("Database error: " + ex.getMessage());
            }
        });

        Button LoginButton = new Button("Login");
        LoginButton.setOnAction(e -> {

            String user = username.getText();
            String pass = password.getText();

            if (user.isEmpty() || pass.isEmpty()) {
                showError("Please enter username and password");
                return;
            }

            try (Connection conn = Database.connect()) {

                String sql = "SELECT password, role FROM users WHERE username = ?";
                PreparedStatement stmt = conn.prepareStatement(sql);
                stmt.setString(1, user);

                ResultSet rs = stmt.executeQuery();

                if (!rs.next()) {
                    showError("User does not exist. Please make an account.");
                    return;
                }

                String dbPassword = rs.getString("password");
                String role = rs.getString("role");

                if (!dbPassword.equals(pass)) {
                    showError("Incorrect password for " + role);
                    return;
                }

                if (role.trim().equalsIgnoreCase("member")) {
                    memberDashboard dashboard = new memberDashboard(stage, username.getText());
                    stage.setScene(dashboard.getScene());
                    stage.setTitle("Member Dashboard");
                    stage.setResizable(false);

                } else if (role.trim().equalsIgnoreCase("admin")) {
                    adminDashboard admDashboard = new adminDashboard(stage, username.getText());
                    stage.setScene(admDashboard.getScene());
                    stage.setTitle("Admin Dashboard");
                    stage.setResizable(false);

                } else if (role.trim().equalsIgnoreCase("employee")) {
                    employeeDashboard jobDashboard = new employeeDashboard();
                    stage.setScene(jobDashboard.getScene());
                    stage.setTitle("Employee Dashboard");
                    stage.setResizable(false);

                }


            } catch (SQLException ex) {
                showError("Database error: " + ex.getMessage());
            }
        });

        // Addition to appear in the GUI
        mainBox.getChildren().addAll(RedLabel1, RedLabel2, username, password, LoginButton, logoImg, registerButton);

        // Stage
        stage.setTitle("Aspire Fitness Registration");
        stage.setScene(scene);
        stage.show();
        stage.setResizable(false);
        stage.getIcons().add(logo);
    }

    // Error
    private void showError(String message) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setTitle("Error");
        alert.setHeaderText(null);
        alert.setContentText(message);
        alert.showAndWait();
    }



    public static void main(String[] args) {
        launch();
    }
}