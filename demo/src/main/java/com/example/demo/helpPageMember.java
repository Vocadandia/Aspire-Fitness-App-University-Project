package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ScrollPane;
import javafx.scene.control.TextArea;
import javafx.scene.layout.VBox;
import javafx.scene.Scene;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

public class helpPageMember {

    private String username;
    private Stage stage;

    // Constructor to store stage from Main.java
    public helpPageMember(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public Scene getScene() {

        // Layout
        VBox helpVBox = new VBox(10);
        helpVBox.setAlignment(Pos.CENTER);

        // Buttons
        Button goBack = new Button("← Go Back");
        goBack.setAlignment(Pos.CENTER);
        goBack.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        goBack.setTextFill(Color.BLACK);
        goBack.setPrefWidth(140);
        goBack.setPrefHeight(25);
        goBack.setTranslateX(-175);
        goBack.setTranslateY(-645);
        goBack.setOnAction(e -> {

            memberDashboard dashboard = new memberDashboard(stage, username);
            stage.setScene(dashboard.getScene());
            stage.setTitle("Member Dashboard");
            stage.setResizable(false);

        });

        // Labels
        TextArea usefulInformation = new TextArea("What rep ranges are recommended?\n 1-5 reps → Strength - best for increasing raw lifting numbers in exercises.\n" +
                "6-12 reps → Hypertrophy - the 'bodybuilding zone'; the most balanced for size.\n 12+ reps → Endurance - useful in fatigue resistance and body conditioning." +
                "\n\nWhat are isometric exercises?\n Isometrics are muscular force production without changing length at the joints.\n They build strength at the exact position trained." +
                "\n They safely load tendons; improving joint resilience.\n They reduce tendon/joint pain; common in rehabilitation settings. " +
                "You learn this during rehabilitation practices classes if you decide to book a session. They are low-fatigue exercises meaning there is a low risk of overtraining." +
                "\n\nHow can I get a refund?\n" +
                "On the memberships page you can press 'Cancel Membership' and provide proof with a screenshot and your MemberID as evidence and detailing a reason for why you've cancelled your membership." +
                "\n\nAm I able to have a look around Aspire Fitness before making a decision on purchasing a membership?" +
                "\nYes you are allowed to as long as you tell one of our receptionists on site." +
                "\n\nWhat happens when my balance is too low when renewing a monthly membership?" +
                "\nIf in the event your balance is lower than the membership price, the system will automatically remove the membership from your account which will prevent you from accessing our facilities unless renewed." +
                "\n\nWhat should I do if I forget my login details?" +
                "\nNot to worry! You can speak to a receptionist and they will gladly ask for confirmation about your name, address and when you first created the account to prevent accounts being stolen." +
                "\n\nCan I use the app without an active membership?" +
                "\nYes you can however you will not be able to do certain things on the app such as booking classes as that is member-exclusive." +
                "\n\nWhat do I expect during my first visit to Aspire Fitness with a membership?" +
                "\nYou will be greeted by one of our employees who will give you a quick tour of the site as well as explaining facilities and answering any questions at the end of the tour." +
                "\n\nCan I record my personal records on the app?" +
                "\nYou can by clicking on the 'Statistics Overview' window and inputting your memberID as well as the exercises and personal record achieved." +
                "\n\nWhat to do if an injury happens within the facility?" +
                "\nCall one of our employees and we will help assist the injured individual." +
                "\n\nHow can I reduce the risk of injury while training?" +
                "\nDoing simple stretches or lighter loads at the start of your workout ensures that the risk of injury are significantly reduced." +
                "\n\nWhat should I do if I feel pain during a workout?" +
                "\nIf you experience a sharp or unusual pain during your training, stop the exercise immediately. Any pain that worsens during exercise should not be ignored. Rest the affected area for a few days and consider modifying your training. If pain persists speak to one of our physiotherapists." +
                "\n\nCan I continue training with a minor injury?" +
                "\nAbsolutely! You should avoid movements that aggravate the injury by focusing on alternative exercises to strengthen the injured site. Listening to your body is the key to prevening a minor issue from becoming chronic or serious." +
                "\n\nShould I consult a professional before starting rehabilitation exercises?" +
                "\nIf your injury is moderate to severe or you think you have an underlying injury, it's strongly recommended to consult a physiotherapist before starting rehabilitation exercises." +
                "\n\nWhat to do if I want to ask a question that belongs in another category?" +
                "\nSpeak to one of our employees and we will assist you with any queries."
        );

        usefulInformation.setWrapText(true);
        usefulInformation.setEditable(false);
        usefulInformation.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        usefulInformation.setPrefHeight(550);
        usefulInformation.setPrefWidth(350);
        usefulInformation.setTranslateY(145);

        ScrollPane usefulInformationPane = new ScrollPane(usefulInformation);
        usefulInformationPane.setFitToWidth(true);
        usefulInformationPane.setPrefHeight(550);


        Label RedLabel1 = new Label("ASPIRE FITNESS");
        RedLabel1.setAlignment(Pos.CENTER);
        RedLabel1.setTextFill(Color.BLACK);
        RedLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel1.setPrefWidth(500);
        RedLabel1.setPrefHeight(65);
        RedLabel1.setTranslateY(177);

        Label RedLabel2 = new Label("ASPIRE FITNESS");
        RedLabel2.setTextFill(Color.BLACK);
        RedLabel2.setAlignment(Pos.CENTER);
        RedLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000; -fx-padding: 10; -fx-border-color: #550000");
        RedLabel2.setPrefWidth(500);
        RedLabel2.setPrefHeight(65);
        RedLabel2.setTranslateY(-683);

        helpVBox.getChildren().addAll(usefulInformation, RedLabel1, RedLabel2, goBack);

        return new Scene(helpVBox, 500, 850);
    }
}
