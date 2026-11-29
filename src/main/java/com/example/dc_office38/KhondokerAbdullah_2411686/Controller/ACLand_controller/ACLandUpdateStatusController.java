package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.ACLand_controller;


import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class ACLandUpdateStatusController {
    @FXML
    private ComboBox<ServiceApplication> applicationComboBox;
    @FXML
    private Label currentStatusLabel;
    @FXML
    private ComboBox<String> newStatusComboBox;
    @FXML
    private TextField remarksField;

    @FXML
    public void initialize() {
        newStatusComboBox.getItems().addAll("Pending", "Under Review", "Verified", "Forwarded to DC", "Approved", "Rejected");
        reloadApps();
    }

    private void reloadApps() {
        applicationComboBox.getItems().clear();
        ArrayList<ServiceApplication> all = Utility.loadObject("ServiceApplicationData.bin");
        applicationComboBox.getItems().addAll(all);
    }

    @FXML
    public void appSelectedOnAction(ActionEvent event) {
        ServiceApplication app = applicationComboBox.getValue();
        if (app != null) {
            currentStatusLabel.setText("Current Status: " + app.getStatus());
        }
    }

    @FXML
    public void updateStatusOnAction(ActionEvent event) {
        ServiceApplication app = applicationComboBox.getValue();
        String newStatus = newStatusComboBox.getValue();
        String remarks = remarksField.getText().trim();

        if (app == null || newStatus == null) {
            Utility.showAlert("Validation Error", "Select an application and a new status.");
            return;
        }
        boolean ok = SessionManager.loggedInACLand.updateApplicationStatus(app.getApplicationId(), newStatus, remarks);
        if (ok) {
            Utility.showAlert("Status Updated", "Application " + app.getApplicationId() + " updated to '" + newStatus + "'.");
            reloadApps();
            currentStatusLabel.setText("Current Status: " + newStatus);
        }
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "AC (Land) Dashboard", "ACLand_2411686/ACLandDashboardView.fxml");
    }
}
