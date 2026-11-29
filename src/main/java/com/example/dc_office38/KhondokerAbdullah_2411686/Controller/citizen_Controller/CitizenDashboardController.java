package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.citizen_Controller;

import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CitizenDashboardController {
    @FXML
    private Label welcomeLabel;

    @FXML
    public void initialize() {
        if (SessionManager.loggedInCitizen != null) {
            welcomeLabel.setText("Welcome, " + SessionManager.loggedInCitizen.getName()
                    + " (NID: " + SessionManager.loggedInCitizen.getNid() + ")");
        }
    }

    @FXML
    public void applyServiceOnAction(ActionEvent event) {
        Utility.openFxml(event, "Apply for a Service", "Citizen_2411686/CitizenApplyServiceView.fxml");
    }

    @FXML
    public void trackApplicationOnAction(ActionEvent event) {
        Utility.openFxml(event, "Track Application Status", "Citizen_2411686/CitizenTrackApplicationView.fxml");
    }

    @FXML
    public void servicesGuidelinesOnAction(ActionEvent event) {
        Utility.openFxml(event, "Services & Guidelines", "Citizen_2411686/CitizenServiceGuidelinesView.fxml");
    }

    @FXML
    public void uploadAdditionalDocsOnAction(ActionEvent event) {
        Utility.openFxml(event, "Upload Additional Documents", "Citizen_2411686/CitizenUploadDocumentsView.fxml");
    }

    @FXML
    public void payServiceFeeOnAction(ActionEvent event) {
        Utility.openFxml(event, "Pay Service Fee & Receipt", "Citizen_2411686/CitizenPayFeeView.fxml");
    }

    @FXML
    public void requestCorrectionOnAction(ActionEvent event) {
        Utility.openFxml(event, "Request Correction / Reconsideration", "Citizen_2411686/CitizenCorrectionRequestView.fxml");
    }

    @FXML
    public void bookAppointmentOnAction(ActionEvent event) {
        Utility.openFxml(event, "Book DC Office Appointment", "Citizen_2411686/CitizenBookAppointmentView.fxml");
    }

    @FXML
    public void complaintFeedbackOnAction(ActionEvent event) {
        Utility.openFxml(event, "Complaint & Feedback", "Citizen_2411686/CitizenComplaintView.fxml");
    }

    @FXML
    public void logoutOnAction(ActionEvent event) {
        if (SessionManager.loggedInCitizen != null) {
            SessionManager.loggedInCitizen.logout();
            SessionManager.loggedInCitizen = null;
        }
        Utility.openFxml(event, "DC Office Operations Management System", "LoginView.fxml");
    }
}
