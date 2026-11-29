package com.example.dc_office38.shahara2420955.Controller.executive_magistrate;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class InvestigationReportTableControllerView
{
    @javafx.fxml.FXML
    private TableColumn<InvestigationReportTableControllerView,String> caseidcol;
    @javafx.fxml.FXML
    private TableColumn<InvestigationReportTableControllerView,Integer> reportidcol;
    @javafx.fxml.FXML
    private DatePicker reportdatedatepicker;
    @javafx.fxml.FXML
    private TableColumn<InvestigationReportTableControllerView,String> investigatornamecol;
    @javafx.fxml.FXML
    private TextField caseidtextfield;
    @javafx.fxml.FXML
    private TextField reportidtextfield;
    @javafx.fxml.FXML
    private TextField investigatornametextfield;
    @javafx.fxml.FXML
    private TableView<InvestigationReportTableControllerView> tableview;
    @javafx.fxml.FXML
    private TableColumn<InvestigationReportTableControllerView, LocalDate> reportdatedatepickercol;

    @javafx.fxml.FXML
    public void initialize() {
        caseidcol.setCellValueFactory(new PropertyValueFactory<>("caseid"));
        reportidcol.setCellValueFactory(new PropertyValueFactory<>("reportid"));
        investigatornamecol.setCellValueFactory(new PropertyValueFactory<>("investigatorname"));
        reportdatedatepickercol.setCellValueFactory(new PropertyValueFactory<>("reportdate"));
    }

    @javafx.fxml.FXML
    public void UpdateButton(ActionEvent actionEvent) {
        System.out.println(caseidtextfield.getText());
        System.out.println(reportidtextfield.getText());
        System.out.println(investigatornametextfield.getText());
        System.out.println(reportdatedatepicker.getValue());
    }

    @javafx.fxml.FXML
    public void ViewButton(ActionEvent actionEvent) {
        String caseid = caseidtextfield.getText();
        Integer reportid = Integer.parseInt(reportidtextfield.getText());
        String investigatorname = investigatornametextfield.getText();
        LocalDate reportdate = reportdatedatepicker.getValue();

    }

    @javafx.fxml.FXML
    public void AddButton(ActionEvent actionEvent) {
        String caseid = caseidtextfield.getText();
        Integer reportid = Integer.parseInt(reportidtextfield.getText());
        String investigatorname = investigatornametextfield.getText();
        LocalDate reportdate = reportdatedatepicker.getValue();



    }

    @javafx.fxml.FXML
    public void SearchButton(ActionEvent actionEvent) {

        String caseid = caseidtextfield.getText();
        Integer reportid = Integer.parseInt(reportidtextfield.getText());
        String investigatorname = investigatornametextfield.getText();
        LocalDate reportdate = reportdatedatepicker.getValue();

    }
}