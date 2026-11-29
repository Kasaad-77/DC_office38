package com.example.dc_office38.shahara2420955.Controller.land_officer;

import javafx.event.ActionEvent;
import javafx.scene.control.Label;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class LandOwnershipDetailsControllerView
{
    @javafx.fxml.FXML
    private TextField nationalidtextfield;
    @javafx.fxml.FXML
    private TableColumn<LandOwnershipDetailsControllerView,String> landidcol;
    @javafx.fxml.FXML
    private TextField ownershipdatetextfield;
    @javafx.fxml.FXML
    private TableColumn<LandOwnershipDetailsControllerView, String> ownershipdatecol;
    @javafx.fxml.FXML
    private TextField landidtextfield;
    @javafx.fxml.FXML
    private TextField ownernametextfield;
    @javafx.fxml.FXML
    private TableView<LandOwnershipDetailsControllerView> tableview;
    @javafx.fxml.FXML
    private TableColumn<LandOwnershipDetailsControllerView,Integer> nationalidcol;
    @javafx.fxml.FXML
    private TableColumn<LandOwnershipDetailsControllerView,String> ownernamecol;

    @javafx.fxml.FXML
    public void initialize() {
        landidcol.setCellValueFactory(new PropertyValueFactory<>("landid"));
        ownernamecol.setCellValueFactory(new PropertyValueFactory<>("ownername"));
        nationalidcol.setCellValueFactory(new PropertyValueFactory<>("nationalid"));
        ownershipdatecol.setCellValueFactory(new PropertyValueFactory<>("ownweshipdate"));
    }

    @javafx.fxml.FXML
    public void updatebutton(ActionEvent actionEvent) {
        System.out.println(landidtextfield.getText());
        System.out.println(ownernametextfield.getText());
        System.out.println(nationalidtextfield.getText());
        System.out.println(ownershipdatetextfield.getText());
    }

    @javafx.fxml.FXML
    public void saveButton(ActionEvent actionEvent) {
        String landid = landidtextfield.getText();
        String ownername = ownernametextfield.getText();
        Integer nationalid =Integer.parseInt(nationalidtextfield.getText());
        String ownershipdate = ownershipdatetextfield.getText();

    }
}