package com.example.dc_office38.shahara2420955.Controller.land_officer;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

public class LandInspectionControllerView
{
    @javafx.fxml.FXML
    private TextField inspectornametextfield;
    @javafx.fxml.FXML
    private TextField inspectionidtextfield;
    @javafx.fxml.FXML
    private TableColumn<LandInspectionControllerView,String> landidcol;
    @javafx.fxml.FXML
    private TextField landidtextfield;
    @javafx.fxml.FXML
    private TableView<LandInspectionControllerView> tableview;
    @javafx.fxml.FXML
    private TableColumn<LandInspectionControllerView,Integer> inspectionidcol;
    @javafx.fxml.FXML
    private TableColumn<LandInspectionControllerView,String> inspectornamecol;

    @javafx.fxml.FXML
    public void initialize() {
        inspectionidcol.setCellValueFactory(new PropertyValueFactory<>("inspectionid"));
        inspectornamecol.setCellValueFactory(new PropertyValueFactory<>("inspectorname"));
        landidcol.setCellValueFactory(new PropertyValueFactory<>("landid"));
    }

    @javafx.fxml.FXML
    public void addButton(ActionEvent actionEvent) {
        Integer inspectionid = Integer.parseInt(inspectionidtextfield.getText());
        String inspectorname = inspectornametextfield.getText();
        String landid = landidtextfield.getText();

    }
}