package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.stage.Stage;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class adminDashboard {

    private static final Logger log = LoggerFactory.getLogger(adminDashboard.class);
    private Stage stage;
    private String username;

    // Constructor to store stage from Main.java
    public adminDashboard (Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public Scene getScene() {

        //Layout
        VBox AdminBox = new VBox(10);
        AdminBox.setAlignment(Pos.CENTER);

        //Buttons
        Button viewDatabase = new Button("View Database");
        viewDatabase.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        viewDatabase.setPrefWidth(150);
        viewDatabase.setPrefHeight(150);
        viewDatabase.setTranslateY(-70);
        viewDatabase.setOnAction(e -> {

            viewDatabaseAdmin databaseAdmin = new viewDatabaseAdmin(stage, username);
            stage.setScene(databaseAdmin.getScene());
            stage.setTitle("View Database");
            stage.setResizable(false);

        });

        Button viewEmployee = new Button("View Employees");
        viewEmployee.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        viewEmployee.setPrefWidth(150);
        viewEmployee.setPrefHeight(150);
        viewEmployee.setTranslateY(-50);
        viewEmployee.setOnAction(e -> {

            viewEmployeeAdmin employeeAdmin = new viewEmployeeAdmin(stage, username);
            stage.setScene(employeeAdmin.getScene());
            stage.setTitle("Employee List");
            stage.setResizable(false);

        });

        Button logOut = new Button("Log Out");
        logOut.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        logOut.setPrefHeight(150);
        logOut.setPrefWidth(150);
        logOut.setTranslateY(-30);
        logOut.setAlignment(Pos.CENTER);
        logOut.setOnAction(e -> {

            try {
                new Main().start(stage); // Returns to main screen
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        //Labels
        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setTranslateY(-115);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setTranslateY(595);



        AdminBox.getChildren().addAll(RedLabel1, RedLabel2, viewDatabase, viewEmployee, logOut);

        return new Scene(AdminBox,500, 850);
    }
}



