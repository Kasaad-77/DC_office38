package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.ACLand_controller;



import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class ACLandDashboardController {
    @FXML
    private Label welcomeLabel;

    @FXML
    public void initialize() {
        if (SessionManager.loggedInACLand != null) {
            welcomeLabel.setText("Welcome, " + SessionManager.loggedInACLand.getName()
                    + " | Circle: " + SessionManager.loggedInACLand.getCircleName());
        }
    }

    @FXML
    public void registerCitizenOnAction(ActionEvent event) {
        Utility.openFxml(event, "Register Citizen", "ACLand_2411686/ACLandRegisterCitizenView.fxml");
    }

    @FXML
    public void searchCitizenOnAction(ActionEvent event) {
        Utility.openFxml(event, "Search & View Citizen", "ACLand_2411686/ACLandSearchCitizenView.fxml");
    }

    @FXML
    public void reviewVerifyApplicationsOnAction(ActionEvent event) {
        Utility.openFxml(event, "Review & Verify Applications", "ACLand_2411686/ACLandReviewVerifyApplicationView.fxml");
    }

    @FXML
    public void updateApplicationStatusOnAction(ActionEvent event) {
        Utility.openFxml(event, "Update Application Status", "ACLand_2411686/ACLandUpdateStatusView.fxml");
    }

    @FXML
    public void searchFilterApplicationsOnAction(ActionEvent event) {
        Utility.openFxml(event, "Search & Filter Applications", "ACLand_2411686/ACLandSearchApplicationsView.fxml");
    }

    @FXML
    public void logoutOnAction(ActionEvent event) {
        if (SessionManager.loggedInACLand != null) {
            SessionManager.loggedInACLand.logout();
            SessionManager.loggedInACLand = null;
        }
        Utility.openFxml(event, "DC Office Operations Management System", "LoginView.fxml");
    }
}
