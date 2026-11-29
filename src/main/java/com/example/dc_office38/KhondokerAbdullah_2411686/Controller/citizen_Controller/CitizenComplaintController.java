package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.citizen_Controller;
import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.CitizenComplaint;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

public class CitizenComplaintController {
    @FXML
    private ComboBox<String> categoryComboBox;
    @FXML
    private TextField relatedAppIdField;
    @FXML
    private TextField subjectField;
    @FXML
    private TextArea descriptionArea;
    @FXML
    private TextField trackRefField;

    @FXML
    public void initialize() {
        categoryComboBox.getItems().addAll("Delay in Processing", "Staff Behavior", "Document Error", "General Feedback");
    }

    @FXML
    public void submitComplaintOnAction(ActionEvent event) {
        String cat = categoryComboBox.getValue();
        String appId = relatedAppIdField.getText().trim();
        String sub = subjectField.getText().trim();
        String desc = descriptionArea.getText().trim();

        if (cat == null || sub.isEmpty() || desc.isEmpty()) {
            Utility.showAlert("Validation Error", "Category, Subject, and Description are required.");
            return;
        }

        String ref = "CMP-" + (100 + new Random().nextInt(900));
        CitizenComplaint complaint = new CitizenComplaint(
                ref, SessionManager.loggedInCitizen.getUserId(), appId,
                cat, sub, desc, "None", LocalDate.now(), "Open"
        );
        SessionManager.loggedInCitizen.submitComplaint(complaint);
        Utility.showAlert("Complaint Submitted", "Your Complaint Reference Number: " + ref);
        subjectField.clear();
        descriptionArea.clear();
    }

    @FXML
    public void trackComplaintOnAction(ActionEvent event) {
        String ref = trackRefField.getText().trim();
        if (ref.isEmpty()) {
            Utility.showAlert("Validation Error", "Enter a Complaint Reference (e.g., CMP-701).");
            return;
        }
        ArrayList<CitizenComplaint> list = Utility.loadObject("CitizenComplaintData.bin");
        for (CitizenComplaint c : list) {
            if (c.getComplaintRef().equalsIgnoreCase(ref) && c.getCitizenId() == SessionManager.loggedInCitizen.getUserId()) {
                Utility.showAlert("Complaint Status",
                        "Ref: " + c.getComplaintRef() + "\nSubject: " + c.getSubject() + "\nStatus: " + c.getStatus());
                return;
            }
        }
        Utility.showAlert("Not Found", "No complaint found with reference: " + ref);
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }
}
