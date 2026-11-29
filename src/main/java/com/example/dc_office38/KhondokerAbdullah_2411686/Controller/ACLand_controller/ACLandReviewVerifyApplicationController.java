package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.ACLand_controller;


import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class ACLandReviewVerifyApplicationController {
    @FXML
    private ComboBox<ServiceApplication> applicationComboBox;
    @FXML
    private TextArea applicationDetailsArea;
    @FXML
    private TextField reviewRemarksField;

    @FXML
    public void initialize() {
        loadApplications();
    }

    private void loadApplications() {
        applicationComboBox.getItems().clear();
        ArrayList<ServiceApplication> all = Utility.loadObject("ServiceApplicationData.bin");
        applicationComboBox.getItems().addAll(all);
    }

    @FXML
    public void applicationSelectedOnAction(ActionEvent event) {
        ServiceApplication app = applicationComboBox.getValue();
        if (app != null) {
            applicationDetailsArea.setText(
                    "Application ID: " + app.getApplicationId() + "\n" +
                    "Applicant: " + app.getApplicantName() + " (NID: " + app.getCitizenNid() + ")\n" +
                    "Service: " + app.getServiceType() + "\n" +
                    "Details: " + app.getDetails() + "\n" +
                    "Attached Docs: " + app.getAttachedDocuments() + "\n" +
                    "Payment Status: " + app.getPaymentStatus() + " (" + app.getPayableFee() + " BDT)\n" +
                    "Current Status: " + app.getStatus() + "\n" +
                    "Remarks: " + app.getReviewRemarks()
            );
        }
    }

    @FXML
    public void completeReviewOnAction(ActionEvent event) {
        ServiceApplication app = applicationComboBox.getValue();
        String remarks = reviewRemarksField.getText().trim();
        if (app == null || remarks.isEmpty()) {
            Utility.showAlert("Validation Error", "Select an application and enter review remarks.");
            return;
        }
        boolean ok = SessionManager.loggedInACLand.reviewApplication(app.getApplicationId(), remarks);
        if (ok) {
            Utility.showAlert("Review Saved", "Application " + app.getApplicationId() + " marked as 'Under Review'.");
            loadApplications();
        }
    }

    @FXML
    public void verifyApplicationOnAction(ActionEvent event) {
        ServiceApplication app = applicationComboBox.getValue();
        if (app == null) {
            Utility.showAlert("Selection Required", "Please select an application to verify.");
            return;
        }
        if (app.getAttachedDocuments() == null || app.getAttachedDocuments().isEmpty()) {
            Utility.showAlert("Verification Failed", "Application lacks supporting documents!");
            return;
        }
        boolean ok = SessionManager.loggedInACLand.verifyApplication(app.getApplicationId());
        if (ok) {
            Utility.showAlert("Verified", "Application " + app.getApplicationId() + " status changed to 'Verified'!");
            loadApplications();
        }
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "AC (Land) Dashboard", "ACLand_2411686/ACLandDashboardView.fxml");
    }
}
