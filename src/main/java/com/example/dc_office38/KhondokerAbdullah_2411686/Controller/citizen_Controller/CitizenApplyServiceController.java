package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.citizen_Controller;

import com.example.dc_office38.KhondokerAbdullah_2411686.Citizen;
import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.stage.FileChooser;

import java.io.File;
import java.time.LocalDate;
import java.util.Random;

public class CitizenApplyServiceController {
    @FXML
    private ComboBox<String> serviceComboBox;
    @FXML
    private TextField applicantNameField;
    @FXML
    private TextField contactPhoneField;
    @FXML
    private TextArea detailsTextArea;
    @FXML
    private Label uploadedFileLabel;
    @FXML
    private Label feeInfoLabel;

    private String selectedDocName = "";

    @FXML
    public void initialize() {
        serviceComboBox.getItems().addAll(
                "Land Mutation (Namjari)",
                "Certified Khatian / Porcha Copy",
                "Land Development Tax (Khajna)",
                "General Certificate / NOC"
        );
        Citizen c = SessionManager.loggedInCitizen;
        if (c != null) {
            applicantNameField.setText(c.getName());
            contactPhoneField.setText(c.getMobileNumber());
        }
    }

    @FXML
    public void serviceSelectedOnAction(ActionEvent event) {
        String service = serviceComboBox.getValue();
        double fee = getServiceFee(service);
        feeInfoLabel.setText("Applicable Fee: " + fee + " BDT | Required: NID & Supporting Deed/Khatian");
    }

    private double getServiceFee(String service) {
        if (service == null) return 0.0;
        if (service.contains("Mutation")) return 1150.0;
        if (service.contains("Khatian")) return 100.0;
        if (service.contains("Tax")) return 500.0;
        return 200.0;
    }

    @FXML
    public void chooseDocumentOnAction(ActionEvent event) {
        FileChooser fc = new FileChooser();
        fc.setTitle("Select Supporting Document");
        File file = fc.showOpenDialog(null);
        if (file != null) {
            selectedDocName = file.getName();
            uploadedFileLabel.setText(selectedDocName);
        }
    }

    @FXML
    public void submitApplicationOnAction(ActionEvent event) {
        String service = serviceComboBox.getValue();
        String name = applicantNameField.getText().trim();
        String phone = contactPhoneField.getText().trim();
        String details = detailsTextArea.getText().trim();

        if (service == null || name.isEmpty() || phone.isEmpty() || details.isEmpty()) {
            Utility.showAlert("Validation Error", "Please select a service and fill all mandatory fields.");
            return;
        }
        if (selectedDocName.isEmpty()) {
            Utility.showAlert("Validation Error", "Please upload at least one supporting document.");
            return;
        }

        Citizen c = SessionManager.loggedInCitizen;
        Random rand = new Random();
        String appId = "APP-" + (100 + rand.nextInt(900));
        double fee = getServiceFee(service);

        ServiceApplication app = new ServiceApplication(
                appId, c.getUserId(), c.getNid(), name, phone,
                service, details, selectedDocName, LocalDate.now(),
                "Submitted", fee, "Unpaid", "Submitted by Citizen"
        );
        c.submitServiceApplication(app);
        Utility.showAlert("Application Submitted",
                "Application ID: " + appId + "\nService: " + service + "\nStatus: Submitted\nFee: " + fee + " BDT");
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }
}
