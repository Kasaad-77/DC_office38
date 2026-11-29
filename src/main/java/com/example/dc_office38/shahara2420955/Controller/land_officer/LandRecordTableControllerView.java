package com.example.dc_office38.shahara2420955.Controller.land_officer;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class LandRecordTableControllerView
{
    @javafx.fxml.FXML
    private TableColumn<LandRecordTableControllerView,String> locationcol;
    @javafx.fxml.FXML
    private TableColumn<LandRecordTableControllerView,String> landidcol;
    @javafx.fxml.FXML
    private TextField searchlandtextfield;
    @javafx.fxml.FXML
    private TextField landidtextfield;
    @javafx.fxml.FXML
    private TextField ownernametextfield;
    @javafx.fxml.FXML
    private TableView<LandRecordTableControllerView> tableview;
    @javafx.fxml.FXML
    private TextField locationtextfield;
    @javafx.fxml.FXML
    private TableColumn<LandRecordTableControllerView,String> searchlandcol;
    @javafx.fxml.FXML
    private TableColumn<LandRecordTableControllerView,String> ownernamecol;

    @javafx.fxml.FXML
    public void initialize() {
        landidcol.setCellValueFactory(new PropertyValueFactory<>("landid"));
        ownernamecol.setCellValueFactory(new PropertyValueFactory<>("ownername"));
        locationcol.setCellValueFactory(new PropertyValueFactory<>("location"));
        searchlandcol.setCellValueFactory(new PropertyValueFactory<>("searchland"));
    }

    @javafx.fxml.FXML
    public void searchButton(ActionEvent actionEvent) {
        String landid = landidtextfield.getText();
        String ownername = ownernametextfield.getText();
        String location = locationtextfield.getText();
        String searchland = searchlandtextfield.getText();
    }

    @javafx.fxml.FXML
    public void deleteButton(ActionEvent actionEvent) {
        landidtextfield.clear();
        ownernametextfield.clear();
        locationtextfield.clear();
        searchlandtextfield.clear();

    }

    @javafx.fxml.FXML
    public void addbutton(ActionEvent actionEvent) {
        String landid = landidtextfield.getText();
        String ownername = ownernametextfield.getText();
        String location = locationtextfield.getText();
        String searchland = searchlandtextfield.getText();

    }

    @javafx.fxml.FXML
    public void updateButton(ActionEvent actionEvent) {
        System.out.println(landidtextfield.getText());
        System.out.println(ownernametextfield.getText());
        System.out.println(locationtextfield.getText());
        System.out.println(searchlandtextfield.getText());
    }
}