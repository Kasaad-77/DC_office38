package com.example.dc_office38.shahara2420955.Controller.land_officer;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class LandOfficerDashboardControllerView
{
    @javafx.fxml.FXML
    private TextField pendingapplicationtextfield;
    @javafx.fxml.FXML
    private TextField totallandrecordtextfield;
    @javafx.fxml.FXML
    private TableColumn<LandOfficerDashboardControllerView,String> pendingapplicationcol;
    @javafx.fxml.FXML
    private TableView<LandOfficerDashboardControllerView> tableview;
    @javafx.fxml.FXML
    private TableColumn<LandOfficerDashboardControllerView,String> totallandrecordcol;

    @javafx.fxml.FXML
    public void initialize() {
        totallandrecordcol.setCellValueFactory(new PropertyValueFactory<>("totallandrecord"));
        pendingapplicationcol.setCellValueFactory(new PropertyValueFactory<>("pendingapplication"));

    }

    @javafx.fxml.FXML
    public void landrecordButton(ActionEvent actionEvent) {
        String totallandrecord = totallandrecordtextfield.getText();
        String pendingapplication = pendingapplicationtextfield.getText();


    }

    @javafx.fxml.FXML
    public void logoutButton(ActionEvent actionEvent) {
        System.out.println("logout Button clicked");

    }
}