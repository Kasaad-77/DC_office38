package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.ACLand_controller;


import com.example.dc_office38.KhondokerAbdullah_2411686.Citizen;
import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class ACLandRegisterCitizenController {
    @FXML
    private TextField userIdField;
    @FXML
    private TextField nameField;
    @FXML
    private TextField nidField;
    @FXML
    private TextField mobileField;
    @FXML
    private TextField addressField;
    @FXML
    private TextField passwordField;

    @FXML
    public void registerCitizenOnAction(ActionEvent event) {
        String idStr = userIdField.getText().trim();
        String name = nameField.getText().trim();
        String nid = nidField.getText().trim();
        String mobile = mobileField.getText().trim();
        String address = addressField.getText().trim();
        String password = passwordField.getText().trim();

        if (idStr.isEmpty() || name.isEmpty() || nid.isEmpty() || mobile.isEmpty() || address.isEmpty() || password.isEmpty()) {
            Utility.showAlert("Validation Error", "All fields are required to register a Citizen.");
            return;
        }

        int id;
        try {
            id = Integer.parseInt(idStr);
        } catch (NumberFormatException e) {
            Utility.showAlert("Validation Error", "Citizen User ID must be an integer.");
            return;
        }

        Citizen newCitizen = new Citizen(id, name, password, nid, mobile, address);
        boolean success = SessionManager.loggedInACLand.registerCitizen(newCitizen);
        if (success) {
            Utility.showAlert("Success", "Citizen '" + name + "' registered successfully!\nLogin ID: " + id);
            Utility.openFxml(event, "AC (Land) Dashboard", "ACLand_2411686/ACLandDashboardView.fxml");
        } else {
            Utility.showAlert("Duplicate Error", "A Citizen with this NID or User ID already exists!");
        }
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "AC (Land) Dashboard", "ACLand_2411686/ACLandDashboardView.fxml");
    }
}
