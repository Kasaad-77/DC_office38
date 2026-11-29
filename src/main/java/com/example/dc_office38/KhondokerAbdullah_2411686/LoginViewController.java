package com.example.dc_office38.KhondokerAbdullah_2411686;


import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class LoginViewController {
    @FXML
    private TextField userIdTextField;
    @FXML
    private PasswordField passwordField;
    @FXML
    private ComboBox<String> userTypeComboBox;
    @FXML
    private Label statusLabel;

    @FXML
    public void initialize() {
        userTypeComboBox.getItems().addAll("Citizen", "Assistant Commissioner (Land)");
    }

    @FXML
    public void loginButtonOnAction(ActionEvent actionEvent) {
        String userType = userTypeComboBox.getValue();
        String idText = userIdTextField.getText().trim();
        String password = passwordField.getText().trim();

        if (userType == null || idText.isEmpty() || password.isEmpty()) {
            statusLabel.setText("Please fill in User ID, Password, and select User Type.");
            return;
        }

        int enteredId;
        try {
            enteredId = Integer.parseInt(idText);
        } catch (NumberFormatException e) {
            statusLabel.setText("User ID must be a valid integer (e.g., 2411686 or 5001).");
            return;
        }

        if (userType.equals("Citizen")) {
            ArrayList<Citizen> citizenList = Utility.loadObject("CitizenData.bin");
            for (Citizen c : citizenList) {
                if (c.login(enteredId, password)) {
                    SessionManager.loggedInCitizen = c;
                    Utility.openFxml(actionEvent, "Citizen Dashboard - DC Office", c.getDashboardFxmlPath());
                    return;
                }
            }
            statusLabel.setText("Invalid Citizen ID or Password!");
        } else if (userType.equals("Assistant Commissioner (Land)")) {
            ArrayList<AssistantCommissionerLand> acList = Utility.loadObject("ACLandData.bin");
            for (AssistantCommissionerLand ac : acList) {
                if (ac.login(enteredId, password)) {
                    SessionManager.loggedInACLand = ac;
                    Utility.openFxml(actionEvent, "AC (Land) Dashboard - DC Office", ac.getDashboardFxmlPath());
                    return;
                }
            }
            statusLabel.setText("Invalid AC (Land) ID or Password!");
        }
    }

    @FXML
    public void resetDummyDataOnAction(ActionEvent actionEvent) {
        DummyDataGenerator.generateAllDummyData();
        Utility.showAlert("Dummy Data Reset", "Sample Citizen (ID: 2411686, Pass: 1234) and AC Land (ID: 5001, Pass: 1234) data regenerated!");
    }
}
