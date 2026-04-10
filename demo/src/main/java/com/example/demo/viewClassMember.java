package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class viewClassMember {

    private Stage stage;
    private String username;

    // Constructor to store stage from Main.java
    public viewClassMember (Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public Scene getScene() {

        // Layout
        VBox viewClassVBox = new VBox(0);
        viewClassVBox.setAlignment(Pos.CENTER);

        // Buttons
        Button viewClass = new Button("View Aspire Gym Classes");
        viewClass.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        viewClass.setPrefHeight(75);
        viewClass.setPrefWidth(225);
        viewClass.setAlignment(Pos.CENTER);
        viewClass.setTranslateY(-75);
        viewClass.setOnAction(e -> {

            membershipClasses memberClass = new membershipClasses(stage, username);
            stage.setScene(memberClass.getScene());
            stage.setTitle("View Classes");
            stage.setResizable(false);

        });


        // Labels
        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setTranslateY(462);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setTranslateY(-388);

        viewClassVBox.getChildren().addAll(RedLabel1, RedLabel2, viewClass);

        return new Scene(viewClassVBox, 500, 850);
    }


}
