package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class programmesMember {

    private Stage stage;
    private String username;

    // Constructor to store main stage
    public programmesMember(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public Scene getScene() {

        // Layout
        VBox messagesVBox = new VBox(10);
        messagesVBox.setAlignment(Pos.CENTER);


        // Labels
        Label message1 = new Label("Tendon Strengthening");
        message1.setTextFill(Color.BLACK);
        message1.setAlignment(Pos.CENTER);
        message1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        message1.setPrefWidth(250);
        message1.setPrefHeight(40);
        message1.setTranslateY(-80);

        Label message2 = new Label("Powerlifting");
        message2.setTextFill(Color.BLACK);
        message2.setAlignment(Pos.CENTER);
        message2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        message2.setPrefWidth(250);
        message2.setPrefHeight(40);
        message2.setTranslateY(-50);


        Label message3 = new Label("Rehabilitation");
        message3.setTextFill(Color.BLACK);
        message3.setAlignment(Pos.CENTER);
        message3.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        message3.setPrefWidth(250);
        message3.setPrefHeight(40);
        message3.setTranslateY(-20);

        Label message4 = new Label("Hypertrophy");
        message4.setTextFill(Color.BLACK);
        message4.setAlignment(Pos.CENTER);
        message4.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        message4.setPrefWidth(250);
        message4.setPrefHeight(40);
        message4.setTranslateY(10);

        Label message5 = new Label("Calisthenics");
        message5.setTextFill(Color.BLACK);
        message5.setAlignment(Pos.CENTER);
        message5.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        message5.setPrefWidth(250);
        message5.setPrefHeight(40);
        message5.setTranslateY(40);

        Label message6 = new Label("Joints and Mobility");
        message6.setTextFill(Color.BLACK);
        message6.setAlignment(Pos.CENTER);
        message6.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        message6.setPrefWidth(250);
        message6.setPrefHeight(40);
        message6.setTranslateY(70);

        Label redLabel1 = new Label("ASPIRE FITNESS");
        redLabel1.setTextFill(Color.BLACK);
        redLabel1.setAlignment(Pos.CENTER);
        redLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        redLabel1.setPrefWidth(500);
        redLabel1.setPrefHeight(65);
        redLabel1.setTranslateY(-218);

        Label redLabel2 = new Label("ASPIRE FITNESS");
        redLabel2.setTextFill(Color.BLACK);
        redLabel2.setAlignment(Pos.CENTER);
        redLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        redLabel2.setPrefWidth(500);
        redLabel2.setPrefHeight(65);
        redLabel2.setTranslateY(492);

        // Button
        Button goBack = new Button("← Go Back");
        goBack.setAlignment(Pos.CENTER);
        goBack.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        goBack.setTextFill(Color.BLACK);
        goBack.setPrefWidth(140);
        goBack.setPrefHeight(25);
        goBack.setTranslateX(-165);
        goBack.setTranslateY(-80);
        goBack.setOnAction(e -> {

            memberDashboard dashboard = new memberDashboard(stage, username);
            stage.setScene(dashboard.getScene());
            stage.setTitle("Member Dashboard");
            stage.setResizable(false);

        });


        messagesVBox.getChildren().addAll(goBack, redLabel1, redLabel2, message1, message2, message3, message4, message5, message6);

        return new Scene(messagesVBox, 500, 850);
    }
}
