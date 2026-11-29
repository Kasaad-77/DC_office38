package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.citizen_Controller;

import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.FeePaymentReceipt;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

public class CitizenPayFeeController {
    @FXML
    private ComboBox<ServiceApplication> applicationComboBox;
    @FXML
    private Label feeStatusLabel;
    @FXML
    private ComboBox<String> paymentMethodComboBox;
    @FXML
    private TextField accountNumberField;
    @FXML
    private TextArea receiptTextArea;

    @FXML
    public void initialize() {
        paymentMethodComboBox.getItems().addAll("bKash", "Nagad", "Sonali e-Sheba / Bank Card");
        reloadApps();
    }

    private void reloadApps() {
        applicationComboBox.getItems().clear();
        ArrayList<ServiceApplication> all = Utility.loadObject("ServiceApplicationData.bin");
        int myId = SessionManager.loggedInCitizen.getUserId();
        for (ServiceApplication app : all) {
            if (app.getCitizenId() == myId) {
                applicationComboBox.getItems().add(app);
            }
        }
    }

    @FXML
    public void appSelectedOnAction(ActionEvent event) {
        ServiceApplication app = applicationComboBox.getValue();
        if (app != null) {
            feeStatusLabel.setText("Payable Fee: " + app.getPayableFee() + " BDT | Payment Status: " + app.getPaymentStatus());
        }
    }

    @FXML
    public void proceedPaymentOnAction(ActionEvent event) {
        ServiceApplication app = applicationComboBox.getValue();
        String method = paymentMethodComboBox.getValue();
        String accNo = accountNumberField.getText().trim();

        if (app == null || method == null || accNo.isEmpty()) {
            Utility.showAlert("Validation Error", "Select an application, payment method, and enter account/mobile number.");
            return;
        }
        if (app.getPaymentStatus().equalsIgnoreCase("Paid")) {
            Utility.showAlert("Already Paid", "Fee for " + app.getApplicationId() + " is already paid.");
            return;
        }

        String txnRef = "TXN-" + (1000 + new Random().nextInt(9000));
        FeePaymentReceipt receipt = new FeePaymentReceipt(
                txnRef, app.getApplicationId(), SessionManager.loggedInCitizen.getUserId(),
                method, app.getPayableFee(), LocalDate.now(), "Paid"
        );
        boolean ok = SessionManager.loggedInCitizen.payServiceFee(app.getApplicationId(), receipt);
        if (ok) {
            Utility.showAlert("Payment Successful", "Transaction Ref: " + txnRef + " completed!");
            reloadApps();
            viewReceiptOnAction(event);
        }
    }

    @FXML
    public void viewReceiptOnAction(ActionEvent event) {
        ServiceApplication app = applicationComboBox.getValue();
        if (app == null) {
            Utility.showAlert("Notice", "Select an application to view receipt.");
            return;
        }
        ArrayList<FeePaymentReceipt> receipts = Utility.loadObject("FeePaymentReceiptData.bin");
        for (FeePaymentReceipt r : receipts) {
            if (r.getApplicationId().equals(app.getApplicationId())) {
                receiptTextArea.setText(
                        "=== DC OFFICE PAYMENT RECEIPT ===\n" +
                        "Transaction Ref: " + r.getTransactionRef() + "\n" +
                        "Application ID: " + r.getApplicationId() + "\n" +
                        "Payment Method: " + r.getPaymentMethod() + "\n" +
                        "Amount Paid: " + r.getAmountPaid() + " BDT\n" +
                        "Payment Date: " + r.getPaymentDate() + "\n" +
                        "Status: " + r.getPaymentStatus()
                );
                return;
            }
        }
        receiptTextArea.setText("Receipt not available yet. Please complete payment first.");
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }
}
