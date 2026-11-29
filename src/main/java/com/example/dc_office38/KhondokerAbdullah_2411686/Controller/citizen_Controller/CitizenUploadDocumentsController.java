package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.citizen_Controller;


import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.stage.FileChooser;

import java.io.File;
import java.util.ArrayList;

public class CitizenUploadDocumentsController {
    @FXML
    private ComboBox<ServiceApplication> myApplicationsComboBox;
    @FXML
    private Label currentDocsLabel;
    @FXML
    private Label newFileLabel;

    private String selectedFileName = "";

    @FXML
    public void initialize() {
        loadMyApplications();
    }

    private void loadMyApplications() {
        myApplicationsComboBox.getItems().clear();
        ArrayList<ServiceApplication> all = Utility.loadObject("ServiceApplicationData.bin");
        int myId = SessionManager.loggedInCitizen.getUserId();
        for (ServiceApplication app : all) {
            if (app.getCitizenId() == myId) {
                myApplicationsComboBox.getItems().add(app);
            }
        }
    }

    @FXML
    public void applicationSelectedOnAction(ActionEvent event) {
        ServiceApplication app = myApplicationsComboBox.getValue();
        if (app != null) {
            currentDocsLabel.setText("Existing Documents: " + app.getAttachedDocuments());
        }
    }

    @FXML
    public void chooseFileOnAction(ActionEvent event) {
        FileChooser fc = new FileChooser();
        File f = fc.showOpenDialog(null);
        if (f != null) {
            selectedFileName = f.getName();
            newFileLabel.setText(selectedFileName);
        }
    }

    @FXML
    public void submitDocumentsOnAction(ActionEvent event) {
        ServiceApplication app = myApplicationsComboBox.getValue();
        if (app == null || selectedFileName.isEmpty()) {
            Utility.showAlert("Validation Error", "Select an application and choose a file first.");
            return;
        }
        boolean ok = SessionManager.loggedInCitizen.uploadAdditionalDocument(app.getApplicationId(), selectedFileName);
        if (ok) {
            Utility.showAlert("Success", "Document '" + selectedFileName + "' attached to " + app.getApplicationId());
            selectedFileName = "";
            newFileLabel.setText("No file selected");
            loadMyApplications();
        }
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }
}
