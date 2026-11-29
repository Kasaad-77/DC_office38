package com.example.dc_office38;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class DamagedRecordsLogView {
    @javafx.fxml.FXML
    private Label damageConditionLabel;
    @javafx.fxml.FXML
    private Label damagedPagesLabel;
    @javafx.fxml.FXML
    private TextField damagedPagesTextField;
    @javafx.fxml.FXML
    private Button logDamagedButton;
    @javafx.fxml.FXML
    private Label registerIdLabel;
    @javafx.fxml.FXML
    private TextField totalPagesTextField;
    @javafx.fxml.FXML
    private Button clearLogButton;
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private Label damagedRecordsLogLabel;
    @javafx.fxml.FXML
    private TextField damageConditionTextField;
    @javafx.fxml.FXML
    private TextField registerIdTextField;
    @javafx.fxml.FXML
    private Label totalPagesLabel;

    private final String defaultMessage =
            "Enter register ID, page counts, and damage condition above to log incident";

    private final ArrayList<String> loggedRecords = new ArrayList<>();

    @FXML
    public void initialize() {
        registerIdTextField.setPromptText();
        totalPagesTextField.setPromptText();
        damagedPagesTextField.setPromptText();
        damageConditionTextField.setPromptText();

        makeNumbersOnly(totalPagesTextField);
        makeNumbersOnly(damagedPagesTextField);

        outputLabel.setText(defaultMessage);
    }

    private void makeNumbersOnly(TextField totalPagesTextField) {
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void logDamagedButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearLogButtonOnAction(ActionEvent actionEvent) {
    }
}
