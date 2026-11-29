package com.example.dc_office38.shahara2420955.Controller.land_officer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class LandApplicationTableControllerView
{
    @javafx.fxml.FXML
    private TextField applicantnametextfield;
    @javafx.fxml.FXML
    private TableColumn<LandApplicationTableControllerView,String> applicationidcol;
    @javafx.fxml.FXML
    private TableColumn<LandApplicationTableControllerView,String> applicantnamecol;
    @javafx.fxml.FXML
    private TableColumn<LandApplicationTableControllerView, LocalDate> datecol;
    @javafx.fxml.FXML
    private DatePicker datedatepicker;
    @javafx.fxml.FXML
    private TableView<LandApplicationTableControllerView> tableview;
    @javafx.fxml.FXML
    private TextField applicationidtextfield;

    @javafx.fxml.FXML
    public void initialize() {
        applicantnamecol.setCellValueFactory(new PropertyValueFactory<>("applicantname"));
        applicationidcol.setCellValueFactory(new PropertyValueFactory<>("applicationid"));
        datecol.setCellValueFactory(new PropertyValueFactory<>("date"));
    }

    @javafx.fxml.FXML
    public void rejectButton(ActionEvent actionEvent) {
        applicantnametextfield.setText("Rejected");
        applicationidtextfield.setText("Rejected");
    }

    @javafx.fxml.FXML
    public void approveButton(ActionEvent actionEvent) {
        applicantnametextfield.setText("Approved");
        applicationidtextfield.setText("Approved");


    }
}