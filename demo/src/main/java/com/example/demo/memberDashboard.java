package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class memberDashboard {

    private String username;
    private Stage stage;

    // Constructor to store stage from Main.java
    public memberDashboard (Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }
    public Scene getScene() {

        // Layout
        VBox dashVBox = new VBox(10);

        // Buttons
        Button userProgrammes = new Button("Programmes");
        userProgrammes.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 15px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        userProgrammes.setTranslateX(175);
        userProgrammes.setPrefHeight(70);
        userProgrammes.setPrefWidth(150);
        userProgrammes.setAlignment(Pos.CENTER);
        userProgrammes.setOnAction(e -> {

            programmesMember programMember = new programmesMember(stage, username);
            stage.setScene(programMember.getScene());
            stage.setTitle("Lifting Programmes");
            stage.setResizable(false);

        });

        Button viewClass = new Button("View Classes");
        viewClass.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        viewClass.setTranslateX(175);
        viewClass.setPrefHeight(70);
        viewClass.setPrefWidth(150);
        viewClass.setAlignment(Pos.CENTER);
        viewClass.setOnAction(e -> {

            viewClassMember viewMember = new viewClassMember(stage, username);
            stage.setScene(viewMember.getScene());
            stage.setTitle("View Classes");
            stage.setResizable(false);

        });


        Button paymentHistory = new Button("Payment History");
        paymentHistory.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        paymentHistory.setAlignment(Pos.CENTER);
        paymentHistory.setTranslateX(175);
        paymentHistory.setPrefHeight(70);
        paymentHistory.setPrefWidth(150);
        paymentHistory.setOnAction(e -> {

            paymentHistoryMember payHistory = new paymentHistoryMember(username, stage);
            stage.setScene(payHistory.getScene());
            stage.setTitle("Payment History");
            stage.setResizable(false);

        });


        Button membership = new Button("Memberships");
        membership.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        membership.setAlignment(Pos.CENTER);
        membership.setTranslateX(175);
        membership.setPrefHeight(70);
        membership.setPrefWidth(150);
        membership.setOnAction(e -> {

            membership member = new membership(stage, username);
            stage.setScene(member.getScene());
            stage.setTitle("Memberships");
            stage.setResizable(false);

        });


        Button helpPage = new Button("Help Page");
        helpPage.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        helpPage.setAlignment(Pos.CENTER);
        helpPage.setTranslateX(175);
        helpPage.setPrefHeight(70);
        helpPage.setPrefWidth(150);
        helpPage.setOnAction(e -> {

            helpPageMember FAQPage = new helpPageMember(stage, username);
            stage.setScene(FAQPage.getScene());
            stage.setTitle("Help Page");
            stage.setResizable(false);

        });


        Button statisticsOverview = new Button("Statistics Overview");
        statisticsOverview.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 11px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        statisticsOverview.setTranslateX(175);
        statisticsOverview.setPrefHeight(70);
        statisticsOverview.setPrefWidth(150);
        statisticsOverview.setAlignment(Pos.CENTER);
        statisticsOverview.setOnAction(e -> {

            statisticsOverviewMember stats = new statisticsOverviewMember(username, stage);
            stage.setScene(stats.getScene());
            stage.setTitle("Statistics Overview");
            stage.setResizable(false);

        });


        Button logOut = new Button("Log Out");
        logOut.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        logOut.setTranslateX(175);
        logOut.setPrefHeight(70);
        logOut.setPrefWidth(150);
        logOut.setAlignment(Pos.CENTER);
        logOut.setOnAction(e -> {

            try {
                new Main().start(stage); // Returns to main screen
            } catch (Exception ex) {
                ex.printStackTrace();
            }
        });

        // Labels
        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setTranslateY(0);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setTranslateY(710);


        dashVBox.getChildren().addAll(RedLabel1, RedLabel2, viewClass, membership, paymentHistory, helpPage, statisticsOverview, userProgrammes, logOut);

        return new Scene(dashVBox,500, 850);
    }

}
