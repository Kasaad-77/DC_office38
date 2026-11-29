package com.example.dc_office38.shahara2420955.Controller.land_officer;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class LandVerificationFormControllerView
{
    @javafx.fxml.FXML
    private TableColumn<LandVerificationFormControllerView,String> locationcol;
    @javafx.fxml.FXML
    private TableColumn<LandVerificationFormControllerView,String> landidcol;
    @javafx.fxml.FXML
    private TableColumn<LandVerificationFormControllerView, LocalDate> verificationdatecol;
    @javafx.fxml.FXML
    private ComboBox<String> verificationstatuscombobox;
    @javafx.fxml.FXML
    private TableColumn<LandVerificationFormControllerView,String> verificationstatuscol;
    @javafx.fxml.FXML
    private TextField landidtextfield;
    @javafx.fxml.FXML
    private TextField ownernametextfield;
    @javafx.fxml.FXML
    private DatePicker verificationdatedatepicker;
    @javafx.fxml.FXML
    private TableView<LandVerificationFormControllerView> tableview;
    @javafx.fxml.FXML
    private TextField locationtextfield;
    @javafx.fxml.FXML
    private TableColumn<LandVerificationFormControllerView,String> ownernamecol;

    @javafx.fxml.FXML
    public void initialize() {
        landidcol.setCellValueFactory(new PropertyValueFactory<>("landid"));
        ownernamecol.setCellValueFactory(new PropertyValueFactory<>("ownername"));
        locationcol.setCellValueFactory(new PropertyValueFactory<>("location"));
        verificationdatecol.setCellValueFactory(new PropertyValueFactory<>("verificationdate"));
        verificationstatuscol.setCellValueFactory(new PropertyValueFactory<>("verificationstatus"));
    }

    @javafx.fxml.FXML
    public void submitButton(ActionEvent actionEvent) {
        String landid = landidtextfield.getText();
        String ownername = ownernametextfield.getText();
        String location = locationtextfield.getText();
        LocalDate verificationdate = verificationdatedatepicker.getValue();
        String verificationstatus = verificationstatuscombobox.getValue();
    }
}