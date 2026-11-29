package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.citizen_Controller;

import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceGuideline;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.TextArea;

import java.util.ArrayList;

public class CitizenServiceGuidelinesController {
    @FXML
    private ComboBox<ServiceGuideline> serviceComboBox;
    @FXML
    private TextArea guidelineTextArea;

    @FXML
    public void initialize() {
        ArrayList<ServiceGuideline> list = Utility.loadObject("ServiceGuidelineData.bin");
        serviceComboBox.getItems().addAll(list);
    }

    @FXML
    public void serviceSelectedOnAction(ActionEvent event) {
        ServiceGuideline sg = serviceComboBox.getValue();
        if (sg != null) {
            guidelineTextArea.setText(
                    "Service Name: " + sg.getServiceName() + " [" + sg.getServiceCode() + "]\n" +
                    "Category: " + sg.getCategory() + "\n" +
                    "Applicable Fee: " + sg.getFeeAmount() + " BDT\n" +
                    "Estimated Processing Time: " + sg.getEstimatedProcessingTime() + "\n\n" +
                    "Eligibility Criteria:\n" + sg.getEligibilityCriteria() + "\n\n" +
                    "Required Documents Checklist:\n" + sg.getRequiredDocuments() + "\n\n" +
                    "Instructions:\n" + sg.getInstructions()
            );
        }
    }

    @FXML
    public void downloadChecklistOnAction(ActionEvent event) {
        ServiceGuideline sg = serviceComboBox.getValue();
        if (sg == null) {
            Utility.showAlert("Notice", "Please select a service first.");
            return;
        }
        Utility.showAlert("Checklist Ready",
                "Checklist for " + sg.getServiceName() + ":\n" + sg.getRequiredDocuments());
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }
}
