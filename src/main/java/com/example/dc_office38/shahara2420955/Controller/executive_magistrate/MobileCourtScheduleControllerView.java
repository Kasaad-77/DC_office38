package com.example.dc_office38.shahara2420955.Controller.executive_magistrate;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class MobileCourtScheduleControllerView
{
    @javafx.fxml.FXML
    private TableColumn<MobileCourtScheduleControllerView,String> locationcol;
    @javafx.fxml.FXML
    private TableColumn<MobileCourtScheduleControllerView,String> magistratenamecol;
    @javafx.fxml.FXML
    private TextField magistratenametextfield;
    @javafx.fxml.FXML
    private DatePicker courtdatedatepicker;
    @javafx.fxml.FXML
    private TableColumn<MobileCourtScheduleControllerView, LocalDate> courtdatecol;
    @javafx.fxml.FXML
    private TableColumn<MobileCourtScheduleControllerView,String> courttimecol;
    @javafx.fxml.FXML
    private TableView<MobileCourtScheduleControllerView> tableview;
    @javafx.fxml.FXML
    private TextField locationtextfield;
    @javafx.fxml.FXML
    private TextField courttimetextfield;

    @javafx.fxml.FXML
    public void initialize() {

        locationcol.setCellValueFactory(new PropertyValueFactory<>("location"));
        magistratenamecol.setCellValueFactory(new PropertyValueFactory<>("magistratename"));
        courtdatecol.setCellValueFactory(new PropertyValueFactory<>("courtdate"));
        courttimecol.setCellValueFactory(new PropertyValueFactory<>("courttime"));
    }

    @javafx.fxml.FXML
    public void cancelButton(ActionEvent actionEvent) {
        locationtextfield.clear();
        magistratenametextfield.clear();
        courtdatedatepicker.setValue(null);
        courttimetextfield.clear();

    }

    @javafx.fxml.FXML
    public void updateButton(ActionEvent actionEvent) {
        System.out.println(locationtextfield.getText());
        System.out.println(magistratenametextfield.getText());
        System.out.println(courtdatedatepicker.getValue());
        System.out.println(courttimetextfield.getText());

    }

    @javafx.fxml.FXML
    public void saveButton(ActionEvent actionEvent) {
        String location = locationtextfield.getText();
        String magistratename = magistratenametextfield.getText();
        LocalDate courtdate = courtdatedatepicker.getValue();
        String courttime = courttimetextfield.getText();

    }
}