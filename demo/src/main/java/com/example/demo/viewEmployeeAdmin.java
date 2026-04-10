package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.scene.control.Button;
import javafx.stage.Stage;

public class viewEmployeeAdmin {

    private String username;
    private Stage stage;

    public viewEmployeeAdmin (Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public Scene getScene() {

        //Layout
        VBox viewEmpVBox = new VBox(10);

        //Buttons
        Button goBack = new Button("← Go Back");
        goBack.setAlignment(Pos.CENTER);
        goBack.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        goBack.setTextFill(Color.BLACK);
        goBack.setPrefWidth(140);
        goBack.setPrefHeight(25);
        goBack.setTranslateX(10);
        goBack.setTranslateY(-80);
        goBack.setOnAction(e -> {

            adminDashboard admin = new adminDashboard(stage, username);
            stage.setScene(admin.getScene());
            stage.setTitle("Admin Dashboard");
            stage.setResizable(false);

        });

        //Text Area
        // These are not real people!!
        TextArea employeeList = new TextArea("Employee List:" +
                "\n\nAaron Backangs - CEO" +
                "\nJohn Davidson - Assistant Manager" +
                "\nKarol Brzydzik - Cleaner" +
                "\nDaniel Lorin - Cleaner" +
                "\nBruce Hord - Cleaner" +
                "\nGiovanni Plataino - Receptionist" +
                "\nKariok Vonoslavio - Receptionist" +
                "\nMark Spencer - Physiotherapist" +
                "\nJakneel Sworfice - Rehabilitation Practices Teacher" +
                "\nMariusz Koniakowski - Rehabilitation Practices Teacher" +
                "\nJuhn Borne - Powerlifting Specialist" +
                "\nDevan Eleits - Powerlifting Specialist" +
                "\nDeborah Uzein - Yoga and Pilates Trainer" +
                "\nBoris Lopin - Personal Trainer" +
                "\nSzoma Grover - Physiotherapist" +
                "\nJasmine Donyea - Massage Therapist" +
                "\nVeronicah Mall - Yoga and Pilates Trainer" +
                "\nKarolle Kakrowa - Biking Instructor" +
                "\nJermonak Sabrott - Database and IT Administrator"
        );

        employeeList.setWrapText(true);
        employeeList.setEditable(false);
        employeeList.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 16px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        employeeList.setPrefHeight(550);
        employeeList.setPrefWidth(350);
        employeeList.setTranslateY(0);

        ScrollPane employeeListPane = new ScrollPane(employeeList);
        employeeListPane.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 16px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        employeeListPane.setFitToWidth(true);
        employeeListPane.setPrefHeight(550);


        //Labels
        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setTranslateY(785);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setTranslateY(-75);



        viewEmpVBox.getChildren().addAll(RedLabel1, RedLabel2, goBack, employeeList);

        return new Scene(viewEmpVBox, 500, 850);
    }
}
