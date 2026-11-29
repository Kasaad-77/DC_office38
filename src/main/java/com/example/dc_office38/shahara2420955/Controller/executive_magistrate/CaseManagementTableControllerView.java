package com.example.dc_office38.shahara2420955.Controller.executive_magistrate;

import javafx.application.Application;
import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class CaseManagementTableControllerView
{
    @javafx.fxml.FXML
    private TextField casetitletextfield;
    @javafx.fxml.FXML
    private TextField defendanttextfield;
    @javafx.fxml.FXML
    private TableColumn<CaseManagementTableControllerView,Integer> caseidcol;
    @javafx.fxml.FXML
    private TableColumn <CaseManagementTableControllerView,String>defendantcol;
    @javafx.fxml.FXML
    private TableColumn <CaseManagementTableControllerView,String>statuscol;
    @javafx.fxml.FXML
    private TextField statustextfield;
    @javafx.fxml.FXML
    private TextField caseidtextfield;
    @javafx.fxml.FXML
    private TableColumn<CaseManagementTableControllerView,String> casetitlecol;
    @javafx.fxml.FXML
    private TableView <CaseManagementTableControllerView>tableview;

    @javafx.fxml.FXML
    public void initialize() {
        caseidcol.setCellValueFactory(new PropertyValueFactory<>(" caseid"));
        casetitlecol.setCellValueFactory(new PropertyValueFactory<>(" casetitle"));
        defendantcol.setCellValueFactory(new PropertyValueFactory<>("defendant"));
        statuscol.setCellValueFactory(new PropertyValueFactory<>("status"));

    }

    @javafx.fxml.FXML
    public void AddSearchButton(ActionEvent actionEvent){

        Integer caseid = Integer.parseInt(caseidtextfield.getText());
        String defendant = defendanttextfield.getText();
        String status = statustextfield.getText();

    }

    @javafx.fxml.FXML
    public void AddViewButton(ActionEvent actionEvent) {

        System.out.println(caseidtextfield.getText());
        System.out.println(defendanttextfield.getText());
        System.out.println(statustextfield.getText());

    }

    @javafx.fxml.FXML
    public void AddUpdateButton(ActionEvent actionEvent) {


        System.out.println(caseidtextfield.getText());
        System.out.println(defendanttextfield.getText());
        System.out.println(statustextfield.getText());


    }
}