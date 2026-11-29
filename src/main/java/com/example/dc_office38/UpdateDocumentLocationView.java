package com.example.dc_office38;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class UpdateDocumentLocationView {
    @javafx.fxml.FXML
    private TextField newShelfNumberTextField;
    @javafx.fxml.FXML
    private Label recordRoomLabel;
    @javafx.fxml.FXML
    private Label newShelfNumberLabel;
    @javafx.fxml.FXML
    private Button updateLocationButton;
    @javafx.fxml.FXML
    private TextField documentIdTextField;
    @javafx.fxml.FXML
    private Label updateDocumentLocationLabel;
    @javafx.fxml.FXML
    private Label documentIdLabel;
    @javafx.fxml.FXML
    private Button clearButton;
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private TextField recordRoomTextField;
    @javafx.fxml.FXML
    private Label newRackNumberLabel;
    @javafx.fxml.FXML
    private TextField newRackNumberTextField;

    ArrayList<String> locationHistoryList = new ArrayList<>();

    @FXML
    public void initialize() {
        outputLabel.setText("Enter document ID and target shelf coordinates above.");
    }


    @javafx.fxml.FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void updateLocationButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
    }
}
