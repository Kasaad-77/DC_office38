package com.example.dc_office38.shahara2420955.Controller.executive_magistrate;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class LegalNoticeFormControllerView
{
    @javafx.fxml.FXML
    private TableColumn<LegalNoticeFormControllerView,String> addresscol;
    @javafx.fxml.FXML
    private TableColumn<LegalNoticeFormControllerView, LocalDate> issuedatecol;
    @javafx.fxml.FXML
    private DatePicker issuedatedatepicker;
    @javafx.fxml.FXML
    private TextField recipientnametextfield;
    @javafx.fxml.FXML
    private TextField addresstextfield;
    @javafx.fxml.FXML
    private TableColumn<LegalNoticeFormControllerView,String> recipientnamecol;
    @javafx.fxml.FXML
    private TableView<LegalNoticeFormControllerView> tableview;
    @javafx.fxml.FXML
    private TableColumn<LegalNoticeFormControllerView,String> noticeidcol;
    @javafx.fxml.FXML
    private TextField noticeidtextfield;

    @javafx.fxml.FXML
    public void initialize() {
        noticeidcol.setCellValueFactory(new PropertyValueFactory<>("noticeid"));
        recipientnamecol.setCellValueFactory(new PropertyValueFactory<>("recipientname"));
        issuedatecol.setCellValueFactory(new PropertyValueFactory<>("issuedate"));
        addresscol.setCellValueFactory(new PropertyValueFactory<>("address"));
    }

    @javafx.fxml.FXML
    public void saveButton(ActionEvent actionEvent) {
        String noticeid = noticeidtextfield.getText();
        String recipientname = recipientnametextfield.getText();
        LocalDate issuedate = issuedatedatepicker.getValue();
        String address = addresstextfield.getText();

    }
}