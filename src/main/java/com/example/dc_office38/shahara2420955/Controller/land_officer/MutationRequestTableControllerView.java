package com.example.dc_office38.shahara2420955.Controller.land_officer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class MutationRequestTableControllerView
{
    @javafx.fxml.FXML
    private TableColumn<MutationRequestTableControllerView,String> landidcol;
    @javafx.fxml.FXML
    private TableColumn<MutationRequestTableControllerView,String> applicantsnamecol;
    @javafx.fxml.FXML
    private TableColumn<MutationRequestTableControllerView,String> requestidcol;
    @javafx.fxml.FXML
    private TableColumn<MutationRequestTableControllerView, LocalDate> datecol;
    @javafx.fxml.FXML
    private TextField requestidtextfield;
    @javafx.fxml.FXML
    private DatePicker datedatepicker;
    @javafx.fxml.FXML
    private TextField landidtextfield;
    @javafx.fxml.FXML
    private TableView<MutationRequestTableControllerView> tableview;
    @javafx.fxml.FXML
    private TextField applicantsnametextfield;

    @javafx.fxml.FXML
    public void initialize() {
        applicantsnamecol.setCellValueFactory(new PropertyValueFactory<>("applicantsname"));
        requestidcol.setCellValueFactory(new PropertyValueFactory<>("requestid"));
        landidcol.setCellValueFactory(new PropertyValueFactory<>("landid"));
        datecol.setCellValueFactory(new PropertyValueFactory<>("date"));
    }

    @javafx.fxml.FXML
    public void requestButton(ActionEvent actionEvent) {
        String applicantsname = applicantsnametextfield.getText();
        String requestid = requestidtextfield.getText();
        String landid = landidtextfield.getText();
        LocalDate date = datedatepicker.getValue();

    }

    @javafx.fxml.FXML
    public void searchButton(ActionEvent actionEvent) {
        String applicantsname = applicantsnametextfield.getText();
        String requestid = requestidtextfield.getText();
        String landid = landidtextfield.getText();
        LocalDate date = datedatepicker.getValue();


    }

    @javafx.fxml.FXML
    public void approveButton(ActionEvent actionEvent) {
        applicantsnametextfield.setText("Approved");
        requestidtextfield.setText("Approved");
        landidtextfield.setText("Approved");

    }
}