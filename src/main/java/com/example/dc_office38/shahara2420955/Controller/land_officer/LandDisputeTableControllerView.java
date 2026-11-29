package com.example.dc_office38.shahara2420955.Controller.land_officer;

import javafx.event.ActionEvent;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class LandDisputeTableControllerView
{
    @javafx.fxml.FXML
    private TableColumn<LandDisputeTableControllerView,String> complaintnamecol;
    @javafx.fxml.FXML
    private TableColumn<LandDisputeTableControllerView,Integer> landidcol;
    @javafx.fxml.FXML
    private TextField landidtextfield;
    @javafx.fxml.FXML
    private TableView<LandDisputeTableControllerView> tableview;
    @javafx.fxml.FXML
    private TextField disputeidtextfield;
    @javafx.fxml.FXML
    private TextField complaintnametextfield;
    @javafx.fxml.FXML
    private TableColumn<LandDisputeTableControllerView,Integer> disputeidcol;

    @javafx.fxml.FXML
    public void initialize() {
        disputeidcol.setCellValueFactory(new PropertyValueFactory<>("disputeid"));
        landidcol.setCellValueFactory(new PropertyValueFactory<>("landid"));
        complaintnamecol.setCellValueFactory(new PropertyValueFactory<>("complaintname"));
    }

    @javafx.fxml.FXML
    public void updatebutton(ActionEvent actionEvent) {
        System.out.println(disputeidtextfield.getText());
        System.out.println(landidtextfield.getText());
        System.out.println(complaintnametextfield.getText());

    }

    @javafx.fxml.FXML
    public void searchbutton(ActionEvent actionEvent) {
        String disputeid = disputeidtextfield.getText();
        Integer landid = Integer.parseInt(landidtextfield.getText());
        String complaintname = complaintnametextfield.getText();

    }

    @javafx.fxml.FXML
    public void viewbutton(ActionEvent actionEvent) {
        System.out.println(disputeidtextfield.getText());
        System.out.println(landidtextfield.getText());
        System.out.println(complaintnametextfield.getText());


    }
}