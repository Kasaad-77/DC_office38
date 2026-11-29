package com.example.dc_office38.shahara2420955.Controller.executive_magistrate;

import javafx.event.ActionEvent;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;

import java.time.LocalDate;

public class FineCollectionTableControllerView
{
    @javafx.fxml.FXML
    private TableColumn <FineCollectionTableControllerView,String>caseidcol;
    @javafx.fxml.FXML
    private TextField amounttextfield;
    @javafx.fxml.FXML
    private TextField fineidtextfield;
    @javafx.fxml.FXML
    private TextField personnametextfield;
    @javafx.fxml.FXML
    private TableColumn <FineCollectionTableControllerView,Integer>amountcol;
    @javafx.fxml.FXML
    private TableColumn<FineCollectionTableControllerView,Integer> fineidcol;
    @javafx.fxml.FXML
    private TableColumn <FineCollectionTableControllerView,String>paymentstatuscol;
    @javafx.fxml.FXML
    private TextField caseidtextfield;
    @javafx.fxml.FXML
    private TableView<FineCollectionTableControllerView> tableview;
    @javafx.fxml.FXML
    private TableColumn<FineCollectionTableControllerView,String> personnamecol;
    @javafx.fxml.FXML
    private ComboBox<String> paymentstatuscombobox;

    @javafx.fxml.FXML
    public void initialize() {
        fineidcol.setCellValueFactory(new PropertyValueFactory<>("fineid"));
        amountcol.setCellValueFactory(new PropertyValueFactory<>("amount"));
        caseidcol.setCellValueFactory(new PropertyValueFactory<>("caseid"));
        personnamecol.setCellValueFactory(new PropertyValueFactory<>("personname"));
        paymentstatuscol.setCellValueFactory(new PropertyValueFactory<>("paymentstatus"));
    }

    @javafx.fxml.FXML
    public void UpdateButton(ActionEvent actionEvent) {
        System.out.println(fineidtextfield.getText());
        System.out.println(amounttextfield.getText());
        System.out.println(caseidtextfield.getText());
        System.out.println(personnametextfield.getText());
        System.out.println(paymentstatuscombobox.getValue());
    }

    @javafx.fxml.FXML
    public void addButton(ActionEvent actionEvent) {

        Integer fineid = Integer.parseInt(fineidtextfield.getText());
        Integer amount =Integer.parseInt(amounttextfield.getText());
        String caseid =caseidtextfield.getText();
        String personname = personnametextfield.getText();
        String paymentstatus = paymentstatuscombobox.getValue();
    }
}