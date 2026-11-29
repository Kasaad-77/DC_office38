package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.ACLand_controller;


import com.example.dc_office38.KhondokerAbdullah_2411686.Citizen;
import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextArea;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.util.ArrayList;

public class ACLandSearchCitizenController {
    @FXML
    private TextField searchField;
    @FXML
    private TableView<Citizen> citizenTableView;
    @FXML
    private TableColumn<Citizen, Integer> idColumn;
    @FXML
    private TableColumn<Citizen, String> nameColumn;
    @FXML
    private TableColumn<Citizen, String> nidColumn;
    @FXML
    private TableColumn<Citizen, String> mobileColumn;
    @FXML
    private TextArea citizenDetailsArea;

    @FXML
    public void initialize() {
        idColumn.setCellValueFactory(new PropertyValueFactory<>("userId"));
        nameColumn.setCellValueFactory(new PropertyValueFactory<>("name"));
        nidColumn.setCellValueFactory(new PropertyValueFactory<>("nid"));
        mobileColumn.setCellValueFactory(new PropertyValueFactory<>("mobileNumber"));

        ArrayList<Citizen> all = Utility.loadObject("CitizenData.bin");
        citizenTableView.getItems().addAll(all);
    }

    @FXML
    public void searchCitizenOnAction(ActionEvent event) {
        String query = searchField.getText().trim();
        if (query.isEmpty()) {
            Utility.showAlert("Validation Error", "Enter NID, Name, or User ID to search.");
            return;
        }
        ArrayList<Citizen> results = SessionManager.loggedInACLand.searchCitizens(query);
        citizenTableView.getItems().clear();
        if (results.isEmpty()) {
            Utility.showAlert("No Match", "No Citizen record matched '" + query + "'.");
        } else {
            citizenTableView.getItems().addAll(results);
        }
    }

    @FXML
    public void viewDetailsOnAction(ActionEvent event) {
        Citizen selected = citizenTableView.getSelectionModel().getSelectedItem();
        if (selected == null) {
            Utility.showAlert("Selection Required", "Please select a Citizen row from the table first.");
            return;
        }
        citizenDetailsArea.setText(
                "=== CITIZEN PROFILE DETAILS ===\n" +
                "User ID: " + selected.getUserId() + "\n" +
                "Full Name: " + selected.getName() + "\n" +
                "NID Number: " + selected.getNid() + "\n" +
                "Mobile Number: " + selected.getMobileNumber() + "\n" +
                "Present Address: " + selected.getAddress()
        );
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "AC (Land) Dashboard", "ACLand_2411686/ACLandDashboardView.fxml");
    }
}
