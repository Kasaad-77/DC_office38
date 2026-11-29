package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.citizen_Controller;

import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.CorrectionRequest;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TextArea;
import javafx.stage.FileChooser;

import java.io.File;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

public class CitizenCorrectionRequestController {
    @FXML
    private ComboBox<ServiceApplication> applicationComboBox;
    @FXML
    private ComboBox<String> requestTypeComboBox;
    @FXML
    private TextArea explanationTextArea;
    @FXML
    private Label evidenceLabel;

    private String evidenceFile = "None";

    @FXML
    public void initialize() {
        requestTypeComboBox.getItems().addAll("Data Correction", "Decision Reconsideration / Appeal");
        ArrayList<ServiceApplication> all = Utility.loadObject("ServiceApplicationData.bin");
        int myId = SessionManager.loggedInCitizen.getUserId();
        for (ServiceApplication app : all) {
            if (app.getCitizenId() == myId) {
                applicationComboBox.getItems().add(app);
            }
        }
    }

    @FXML
    public void uploadEvidenceOnAction(ActionEvent event) {
        FileChooser fc = new FileChooser();
        File f = fc.showOpenDialog(null);
        if (f != null) {
            evidenceFile = f.getName();
            evidenceLabel.setText(evidenceFile);
        }
    }

    @FXML
    public void submitRequestOnAction(ActionEvent event) {
        ServiceApplication app = applicationComboBox.getValue();
        String type = requestTypeComboBox.getValue();
        String reason = explanationTextArea.getText().trim();

        if (app == null || type == null || reason.isEmpty()) {
            Utility.showAlert("Validation Error", "Please select an application, request type, and enter an explanation.");
            return;
        }

        String reqId = "REQ-" + (100 + new Random().nextInt(900));
        CorrectionRequest req = new CorrectionRequest(
                reqId, app.getApplicationId(), SessionManager.loggedInCitizen.getUserId(),
                type, reason, evidenceFile, LocalDate.now(), "Pending Review"
        );
        SessionManager.loggedInCitizen.submitCorrectionRequest(req);
        Utility.showAlert("Request Submitted", "Correction/Reconsideration Reference: " + reqId);
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }
}
