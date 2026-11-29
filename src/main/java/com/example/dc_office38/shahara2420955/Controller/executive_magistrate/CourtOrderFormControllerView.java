package com.example.dc_office38.shahara2420955.Controller.executive_magistrate;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class CourtOrderFormControllerView
{
    @javafx.fxml.FXML
    private TableColumn <CourtOrderFormControllerView,Integer>caseidcol;
    @javafx.fxml.FXML
    private TextField orderidtextfield;
    @javafx.fxml.FXML
    private TextField caseidtextfield;
    @javafx.fxml.FXML
    private TableView <CourtOrderFormControllerView>tableview;
    @javafx.fxml.FXML
    private TableColumn <CourtOrderFormControllerView,Integer>orderidcol;
    @javafx.fxml.FXML
    private DatePicker orderdatedatepicker;
    @javafx.fxml.FXML
    private TableColumn <CourtOrderFormControllerView,LocalDate>orderdatecol;

    @javafx.fxml.FXML
    public void initialize() {
        caseidcol.setCellValueFactory(new PropertyValueFactory<>("caseid"));
        orderidcol.setCellValueFactory(new PropertyValueFactory<>("orderid"));
        orderdatecol.setCellValueFactory(new PropertyValueFactory<>("orderdate"));

    }

    @javafx.fxml.FXML
    public void updateButton(ActionEvent actionEvent) {

        System.out.println(caseidtextfield.getText());
        System.out.println(orderidtextfield.getText());
        System.out.println(orderdatedatepicker.getValue());
    }

    @javafx.fxml.FXML
    public void saveButton(ActionEvent actionEvent) {

        Integer caseid = Integer.parseInt(caseidtextfield.getText());
        Integer orderid =Integer.parseInt(orderidtextfield.getText());
        LocalDate orderdate = orderdatedatepicker.getValue();

    }
}