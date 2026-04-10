package com.example.demo;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.stage.Stage;
import java.sql.*;
import java.util.HashMap;
import java.util.Map;

public class membershipClasses {

    private Stage stage;
    private String username;

    public membershipClasses(Stage stage, String username) {
        this.stage = stage;
        this.username = username;
    }

    public Scene getScene() {

        Pane redLabelPane = new Pane();


        VBox membershipVBox = new VBox(10);
        membershipVBox.setAlignment(Pos.CENTER);
        membershipVBox.setPrefWidth(500);
        membershipVBox.setLayoutY(250);

        // Centering the VBox
        membershipVBox.layoutXProperty().bind(redLabelPane.widthProperty().subtract(membershipVBox.widthProperty()).divide(2));



        // Prices
        Map<String, Integer> classPrices = new HashMap<>();
        classPrices.put("Yoga", 3);
        classPrices.put("Boxing", 5);
        classPrices.put("Specialised Powerlifting", 15);
        classPrices.put("Biking", 4);
        classPrices.put("Rehabilitation Practices", 8);

        Label priceLabel = new Label("Select a class");
        priceLabel.setAlignment(Pos.CENTER);
        priceLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 16px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        priceLabel.setTextFill(Color.BLACK);

        Label bookedLabel = new Label("Your bookings will appear here");
        bookedLabel.setAlignment(Pos.CENTER);
        bookedLabel.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 16px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        bookedLabel.setTextFill(Color.BLACK);

        // ComboBoxes
        ComboBox<String> classSelector = new ComboBox<>();
        classSelector.getItems().addAll(
                "Yoga",
                "Boxing",
                "Specialised Powerlifting",
                "Biking",
                "Rehabilitation Practices"
        );
        classSelector.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 14px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");


        ComboBox<String> daySelector = new ComboBox<>();
        daySelector.getItems().addAll(
                "Monday",
                "Tuesday",
                "Wednesday",
                "Thursday",
                "Friday",
                "Saturday",
                "Sunday"
        );
        daySelector.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 14px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");

        // Update price when class choice selected
        classSelector.setOnAction(e -> {
            String selected = classSelector.getValue();
            if (selected != null) {
                int price = classPrices.get(selected);
                priceLabel.setText("Price: $" + price);
            }
        });

        Button goBack = new Button("← Go Back");
        goBack.setAlignment(Pos.CENTER);
        goBack.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 18px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        goBack.setTextFill(Color.BLACK);
        goBack.setPrefWidth(140);
        goBack.setPrefHeight(25);
        goBack.setTranslateX(-175);
        goBack.setTranslateY(-345);
        goBack.setOnAction(e -> {

            memberDashboard dashboard = new memberDashboard(stage, username);
            stage.setScene(dashboard.getScene());
            stage.setTitle("Member Dashboard");
            stage.setResizable(false);

        });

        Button bookBtn = new Button("Book Class");
        bookBtn.setAlignment(Pos.CENTER);
        bookBtn.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 16px;-fx-background-color: #808080; -fx-padding: 10; -fx-border-color: #550000");
        bookBtn.setTextFill(Color.BLACK);
        bookBtn.setOnAction(e -> {

            String selectedClass = classSelector.getValue();
            String selectedDay = daySelector.getValue();

            if (selectedClass == null || selectedDay == null) {
                showError("Select both class and day");
                return;
            }

            int price = classPrices.get(selectedClass);

            try (Connection conn = Database.connect()) {

                // Get user data from database
                String userSql = "SELECT membership, balance FROM users WHERE username = ?";
                PreparedStatement userStmt = conn.prepareStatement(userSql);
                userStmt.setString(1, username);

                ResultSet userRs = userStmt.executeQuery();

                if (!userRs.next()) {
                    showError("User not found");
                    return;
                }

                String membership = userRs.getString("membership");
                int balance = userRs.getInt("balance");

                if (membership.equalsIgnoreCase("None")) {
                    showError("You need a membership");
                    return;
                }

                if (balance < price) {
                    showError("Insufficient balance");
                    return;
                }

                // Establishing limit in database for booking
                String countSql = """
                        SELECT COUNT(*) FROM bookings
                        WHERE username = ?
                        AND strftime('%W', booking_date) = strftime('%W', 'now')
                        """;

                PreparedStatement countStmt = conn.prepareStatement(countSql);
                countStmt.setString(1, username);

                ResultSet countRs = countStmt.executeQuery();
                countRs.next();
                int count = countRs.getInt(1);

                if (count >= 2) {
                    showError("Max 2 bookings per week");
                    return;
                }

                // Duplicate prevention
                String duplicateSql = """
                        SELECT * FROM bookings
                        WHERE username = ?
                        AND class_type = ?
                        AND day = ?
                        """;

                PreparedStatement dupStmt = conn.prepareStatement(duplicateSql);
                dupStmt.setString(1, username);
                dupStmt.setString(2, selectedClass);
                dupStmt.setString(3, selectedDay);

                ResultSet dupRs = dupStmt.executeQuery();

                if (dupRs.next()) {
                    showError("Already booked this class on this day");
                    return;
                }

                // Inserting a booking into database
                String insertSql = """
                        INSERT INTO bookings (username, class_id, class_type, facility_id, day, booking_date)
                        VALUES (?, ?, ?, ?, ?, DATE('now'))
                        """;

                PreparedStatement insertStmt = conn.prepareStatement(insertSql);
                insertStmt.setString(1, username);
                insertStmt.setInt(2, 1);
                insertStmt.setString(3, selectedClass);
                insertStmt.setInt(4, 101);
                insertStmt.setString(5, selectedDay);

                insertStmt.executeUpdate();
                recordPayment(conn, username, "CLASS", selectedClass, price);

                // Removing balance when booking made
                String updateSql = "UPDATE users SET balance = balance - ? WHERE username = ?";
                PreparedStatement updateStmt = conn.prepareStatement(updateSql);
                updateStmt.setInt(1, price);
                updateStmt.setString(2, username);
                updateStmt.executeUpdate();

                showInfo("Booked " + selectedClass + " on " + selectedDay);

                // Refresh booked classes display
                loadBookings(bookedLabel);

            } catch (SQLException ex) {
                showError("Database error: " + ex.getMessage());
            }
        });

        loadBookings(bookedLabel);

        Label redLabel1 = new Label("ASPIRE FITNESS");
        redLabel1.setLayoutX(0);
        redLabel1.setLayoutY(0);
        redLabel1.setAlignment(Pos.CENTER);
        redLabel1.setTextFill(Color.BLACK);
        redLabel1.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000;-fx-padding: 10; -fx-border-color: #550000");
        redLabel1.setPrefWidth(500);
        redLabel1.setPrefHeight(65);

        Label redLabel2 = new Label("ASPIRE FITNESS");
        redLabel2.setLayoutX(0);
        redLabel2.setLayoutY(785);
        redLabel2.setAlignment(Pos.CENTER);
        redLabel2.setTextFill(Color.BLACK);
        redLabel2.setStyle("-fx-font-family: 'Courier New';-fx-font-size: 25px;-fx-background-color: #7F0000;-fx-padding: 10; -fx-border-color: #550000");
        redLabel2.setPrefWidth(500);
        redLabel2.setPrefHeight(65);

        redLabelPane.getChildren().addAll(redLabel1, redLabel2);
        redLabelPane.getChildren().add(membershipVBox);


        membershipVBox.getChildren().addAll(priceLabel, classSelector, daySelector, goBack, bookBtn, bookedLabel);

        return new Scene(redLabelPane, 500, 850);
    }

    private void recordPayment(Connection conn, String username, String type, String item, int amount) {
        try {
            String sql = """
            INSERT INTO recorded_payments (username, payment_type, item_name, amount)
            VALUES (?, ?, ?, ?)
            """;

            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);
            stmt.setString(2, type);
            stmt.setString(3, item);
            stmt.setInt(4, amount);

            stmt.executeUpdate();
            System.out.println("Payment recorded: " + item);

        } catch (SQLException e) {
            showError("Payment logging failed: " + e.getMessage());
        }
    }

    private void loadBookings(Label label) {
        try (Connection conn = Database.connect()) {

            String sql = "SELECT class_type, day FROM bookings WHERE username = ?";
            PreparedStatement stmt = conn.prepareStatement(sql);
            stmt.setString(1, username);

            ResultSet rs = stmt.executeQuery();

            StringBuilder bookings = new StringBuilder("Your Bookings:\n");

            while (rs.next()) {
                bookings.append(rs.getString("class_type"))
                        .append(" - ")
                        .append(rs.getString("day"))
                        .append("\n");
            }

            label.setText(bookings.toString());

        } catch (SQLException e) {
            label.setText("Error loading bookings");
        }
    }

    private void showError(String msg) {
        Alert alert = new Alert(Alert.AlertType.ERROR);
        alert.setContentText(msg);
        alert.showAndWait();
    }

    private void showInfo(String msg) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setContentText(msg);
        alert.showAndWait();
    }
}