package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.citizen_Controller;
import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

public class CitizenTrackApplicationController {
    @FXML
    private TextField appIdTextField;
    @FXML
    private Label statusBadgeLabel;
    @FXML
    private TextArea detailsOutputArea;

    @FXML
    public void checkStatusOnAction(ActionEvent event) {
        String appId = appIdTextField.getText().trim();
        if (appId.isEmpty()) {
            Utility.showAlert("Validation Error", "Please enter an Application ID (e.g., APP-101).");
            return;
        }
        ServiceApplication app = SessionManager.loggedInCitizen.trackApplication(appId);
        if (app == null) {
            statusBadgeLabel.setText("Status: Not Found");
            detailsOutputArea.setText("No application found with ID '" + appId + "' under your account.");
            return;
        }
        statusBadgeLabel.setText("Current Status: " + app.getStatus() + " | Payment: " + app.getPaymentStatus());
        detailsOutputArea.setText(
                "Application ID: " + app.getApplicationId() + "\n" +
                "Service Type: " + app.getServiceType() + "\n" +
                "Submission Date: " + app.getSubmissionDate() + "\n" +
                "Attached Documents: " + app.getAttachedDocuments() + "\n" +
                "Payable Fee: " + app.getPayableFee() + " BDT (" + app.getPaymentStatus() + ")\n" +
                "Latest Office Remarks: " + app.getReviewRemarks()
        );
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }
}
