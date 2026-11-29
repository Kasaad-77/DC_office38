package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.ACLand_controller;



import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceApplication;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class ACLandSearchApplicationsController {
    @FXML
    private TextField keywordField;
    @FXML
    private ComboBox<String> statusFilterComboBox;
    @FXML
    private TableView<ServiceApplication> applicationsTableView;
    @FXML
    private TableColumn<ServiceApplication, String> appIdCol;
    @FXML
    private TableColumn<ServiceApplication, String> applicantCol;
    @FXML
    private TableColumn<ServiceApplication, String> nidCol;
    @FXML
    private TableColumn<ServiceApplication, String> serviceCol;
    @FXML
    private TableColumn<ServiceApplication, String> statusCol;
    @FXML
    private TableColumn<ServiceApplication, String> paymentCol;
    @FXML
    private Label summaryLabel;

    @FXML
    public void initialize() {
        appIdCol.setCellValueFactory(new PropertyValueFactory<>("applicationId"));
        applicantCol.setCellValueFactory(new PropertyValueFactory<>("applicantName"));
        nidCol.setCellValueFactory(new PropertyValueFactory<>("citizenNid"));
        serviceCol.setCellValueFactory(new PropertyValueFactory<>("serviceType"));
        statusCol.setCellValueFactory(new PropertyValueFactory<>("status"));
        paymentCol.setCellValueFactory(new PropertyValueFactory<>("paymentStatus"));

        statusFilterComboBox.getItems().addAll("All", "Submitted", "Pending", "Under Review", "Verified", "Approved", "Rejected");
        statusFilterComboBox.setValue("All");

        ArrayList<ServiceApplication> all = Utility.loadObject("ServiceApplicationData.bin");
        applicationsTableView.getItems().addAll(all);
        summaryLabel.setText("Total Displayed Applications: " + all.size());
    }

    @FXML
    public void searchOnAction(ActionEvent event) {
        String keyword = keywordField.getText();
        String status = statusFilterComboBox.getValue();
        ArrayList<ServiceApplication> filtered = SessionManager.loggedInACLand.searchApplications(keyword, status);

        applicationsTableView.getItems().clear();
        applicationsTableView.getItems().addAll(filtered);
        summaryLabel.setText("Total Displayed Applications: " + filtered.size());

        if (filtered.isEmpty()) {
            Utility.showAlert("No Results", "No applications matched your search criteria.");
        }
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "AC (Land) Dashboard", "ACLand_2411686/ACLandDashboardView.fxml");
    }
}
