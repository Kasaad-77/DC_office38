package com.example.dc_office38;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class SendNotificationView {
    @javafx.fxml.FXML
    private TextField messageBodyTextField;
    @javafx.fxml.FXML
    private Label priorityLabel;
    @javafx.fxml.FXML
    private TextField notificationTitleTextField;
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private Label systemNotificationLabel;
    @javafx.fxml.FXML
    private TextField recipientRoleTextField;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private Label recipientRoleLabel;
    @javafx.fxml.FXML
    private TextField priorityLevelTextField;
    @javafx.fxml.FXML
    private Label notificationTitleLabel;
    @javafx.fxml.FXML
    private Label messageLabel;
    @javafx.fxml.FXML
    private Button sendNotificationButton;

    ArrayList<String> sentNotificationsList = new ArrayList<>();

    @FXML
    public void initialize() {
        outputLabel.setText("Fill in all fields above to send a system notification.");
    }

    @javafx.fxml.FXML
    public void sendNotificationButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
    }
}
