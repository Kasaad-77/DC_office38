package com.example.dc_office38.shahara2420955.Controller.executive_magistrate;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class ComplaintReviewTableControllerView
{
    @javafx.fxml.FXML
    private TableColumn<ComplaintReviewTableControllerView, LocalDate> datecol;
    @javafx.fxml.FXML
    private ComboBox <String>complainttypecombobox;
    @javafx.fxml.FXML
    private TableColumn <ComplaintReviewTableControllerView,String>complainttypecol;
    @javafx.fxml.FXML
    private DatePicker datedatepicker;
    @javafx.fxml.FXML
    private TableView <ComplaintReviewTableControllerView>tableview;
    @javafx.fxml.FXML
    private TableColumn<ComplaintReviewTableControllerView,Integer> complaintidcol;
    @javafx.fxml.FXML
    private TextField complainantnametextfield;
    @javafx.fxml.FXML
    private TableColumn<ComplaintReviewTableControllerView,String> complainantnamecol;
    @javafx.fxml.FXML
    private TextField complaintidtextfield;

    @javafx.fxml.FXML
    public void initialize() {

        complaintidcol.setCellValueFactory(new PropertyValueFactory<>("complaintid"));
        complainantnamecol.setCellValueFactory(new PropertyValueFactory<>("complainantname"));
        complainttypecol.setCellValueFactory(new PropertyValueFactory<>("complainttype"));
        datecol.setCellValueFactory(new PropertyValueFactory<>("date"));
    }

    @javafx.fxml.FXML
    public void updateButton(ActionEvent actionEvent) {
        System.out.println(complaintidtextfield.getText());
        System.out.println(complainantnametextfield.getText());
        System.out.println(complainttypecombobox.getValue());
        System.out.println(datedatepicker.getValue());
    }

    @javafx.fxml.FXML
    public void addButton(ActionEvent actionEvent) {

        Integer complaintid = Integer.parseInt(complaintidtextfield.getText());
        String complaintname = complainantnametextfield.getText();
        String complainttype =complainttypecombobox.getValue();
        LocalDate date = datedatepicker.getValue();
    }

    @javafx.fxml.FXML
    public void viewreceiptbutton(ActionEvent actionEvent) {

        Integer complaintid = Integer.parseInt(complaintidtextfield.getText());
        String complaintname = complainantnametextfield.getText();
        String complainttype =complainttypecombobox.getValue();
        LocalDate date = datedatepicker.getValue();


    }
}