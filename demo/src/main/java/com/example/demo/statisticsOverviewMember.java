package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.control.Label;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.util.HashMap;
import java.util.Map;

public class statisticsOverviewMember {

    private String username;
    private Stage stage;

    // Constructor
    public statisticsOverviewMember(String username, Stage stage) {
        this.username = username;
        this.stage = stage;
    }

    private Map<String, String> records = new HashMap<>();
    public Scene getScene() {

        VBox statsVBox = new VBox(10);
        statsVBox.setAlignment(Pos.CENTER);

        // Labels
        Label recordsLabel = new Label("Your Records:\n");
        recordsLabel.setWrapText(true);

        ScrollPane statsOvScrollPane = new ScrollPane(recordsLabel);
        statsOvScrollPane.setTranslateY(-75);
        statsOvScrollPane.setPrefSize(400, 300);
        statsOvScrollPane.setFitToWidth(true);

        // Text Fields
        TextField inputField = new TextField();
        inputField.setTranslateY(-80);
        inputField.setPromptText("Enter ");

        // Buttons
        Button addRecord = new Button("Add Personal Record");
        addRecord.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        addRecord.setAlignment(Pos.CENTER);
        addRecord.setTranslateY(-75);
        addRecord.setOnAction(e -> {

            try {
                String[] parts = inputField.getText().split(" ");
                if (parts.length < 3) {
                    showError("Invalid format");
                    return;
                }

                String exercise = parts[0].toLowerCase();

                if (records.containsKey(exercise)) {
                    showError("Duplicate record not allowed");
                    return;
                }

                records.put(exercise, inputField.getText());
                updateLabel(recordsLabel);
            } catch (Exception ex) {
                showError("Invalid input");
            }
        });

        Button editRecord = new Button("Edit Records");
        editRecord.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        editRecord.setAlignment(Pos.CENTER);
        editRecord.setTranslateY(-75);
        editRecord.setOnAction(e -> {

            try {
                String[] parts = inputField.getText().split(" ");
                if (parts.length < 3) {
                    showError("Invalid format");
                    return;
                }

                String exercise = parts[0].toLowerCase();

                if (!records.containsKey(exercise)) {
                    showError("Record not found");
                    return;
                }

                records.put(exercise, inputField.getText());
                updateLabel(recordsLabel);
            } catch (Exception ex) {
                showError("Invalid input");
            }
        });

        Button convertKGLB = new Button("Convert KG/LBS");
        convertKGLB.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        convertKGLB.setTranslateY(-75);
        convertKGLB.setOnAction(e -> {

            try {
                String[] parts = inputField.getText().split(" ");
                if (parts.length < 3) {
                    showError("Invalid format");
                    return;
                }

                double weight = Double.parseDouble(parts[1]);

                if (inputField.getText().toLowerCase().contains("kg")) {
                    weight = weight * 2.2;
                    inputField.setText(parts[0] + " " + weight + "" + parts[2]);
                } else {
                    weight = weight / 2.2;
                    inputField.setText(parts[0] + " " + weight + "" + parts[2]);
                }
            } catch (Exception ex) {
                showError("Invalid weight input");
            }
        });

        Button goBack = new Button("← Go Back");
        goBack.setAlignment(Pos.CENTER);
        goBack.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        goBack.setTextFill(Color.BLACK);
        goBack.setPrefWidth(140);
        goBack.setPrefHeight(25);
        goBack.setTranslateX(-175);
        goBack.setTranslateY(-135);
        goBack.setOnAction(e -> {

            memberDashboard dashboard = new memberDashboard(stage, username);
            stage.setScene(dashboard.getScene());
            stage.setTitle("Member Dashboard");
            stage.setResizable(false);

        });

        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setTranslateY(-61);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setTranslateY(649);

        Label format = new Label("Format: Exercise Weight(kg/lb) Reps");
        format.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 12px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        format.setTranslateY(-75);



        statsVBox.getChildren().addAll(RedLabel1, RedLabel2, goBack, format, statsOvScrollPane, inputField, convertKGLB, addRecord, editRecord);

        return new Scene(statsVBox, 500, 850);
    }

    private void updateLabel(Label label) {
        StringBuilder sb = new StringBuilder(new String("Your Records:\n\n"));

        for (String record : records.values()) {
            sb.append(record).append("\n");
        }

        label.setText(sb.toString());
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}
