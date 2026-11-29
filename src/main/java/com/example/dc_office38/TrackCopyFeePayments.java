package com.example.dc_office38;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class TrackCopyFeePayments {
    @javafx.fxml.FXML
    private Button trackPaymentButton;
    @javafx.fxml.FXML
    private TextField applicantNameTextField;
    @javafx.fxml.FXML
    private Label paidAmountLabel;
    @javafx.fxml.FXML
    private Label totalFeeLabel;
    @javafx.fxml.FXML
    private Label applicantNameLabel;
    @javafx.fxml.FXML
    private Label challanNoLabel;
    @javafx.fxml.FXML
    private TextField challanNoTextField;
    @javafx.fxml.FXML
    private Button clearButton;
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private TextField paidAmountTextField;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private TextField totalFeeTextField;
    @javafx.fxml.FXML
    private Label trackCopyFeePaymentsLabel;

    ArrayList<String> paymentRecordsList = new ArrayList<>();

    @FXML
    public void initialize() {
        outputLabel.setText("Enter challan and fee details above to track payment.");
    }

    @javafx.fxml.FXML
    public void trackPaymentButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void clearButtonOnAction(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent actionEvent) {
    }
}
