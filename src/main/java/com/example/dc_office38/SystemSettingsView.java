package com.example.dc_office38;

import javafx.event.ActionEvent;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

public class SystemSettingsView {
    @javafx.fxml.FXML
    private Label maxLoginLabel;
    @javafx.fxml.FXML
    private Label passwordExpiryLabel;
    @javafx.fxml.FXML
    private TextField passwordExpiryDaysTextField;
    @javafx.fxml.FXML
    private Button saveSettingsButton;
    @javafx.fxml.FXML
    private Label sessionTimeoutLabel;
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private TextField sessionTimeoutTextField;
    @javafx.fxml.FXML
    private TextField maxLoginAttemptsTextField;
    @javafx.fxml.FXML
    private Label SystemSettingLabel;

    @javafx.fxml.FXML
    public void saveSettingsButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
    }
}
