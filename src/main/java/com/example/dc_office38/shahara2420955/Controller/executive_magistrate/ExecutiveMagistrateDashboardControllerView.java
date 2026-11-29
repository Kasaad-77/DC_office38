package com.example.dc_office38.shahara2420955.Controller.executive_magistrate;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;


public class ExecutiveMagistrateDashboardControllerView
{
    @javafx.fxml.FXML
    private TextField totalcasestextfield;
    @javafx.fxml.FXML
    private TextField pendingcasestextfield;
    @javafx.fxml.FXML
    private TableView<ExecutiveMagistrateDashboardControllerView> tableview;
    @javafx.fxml.FXML
    private TableColumn<ExecutiveMagistrateDashboardControllerView,String> totalcasescol;
    @javafx.fxml.FXML
    private TableColumn<ExecutiveMagistrateDashboardControllerView,String> pendingcasescol;

    @javafx.fxml.FXML
    public void initialize() {
        pendingcasescol.setCellValueFactory(new PropertyValueFactory<>("pendingcases"));
        totalcasescol.setCellValueFactory(new PropertyValueFactory<>("totalcases"));



    }

    @javafx.fxml.FXML
    public void casemanagementButton(ActionEvent actionEvent) {
        System.out.println("casemanagement Button clicked");

    }

    @javafx.fxml.FXML
    public void mobilecourtButton(ActionEvent actionEvent) {
        System.out.println("mobilecourt Button clicked");

    }
}