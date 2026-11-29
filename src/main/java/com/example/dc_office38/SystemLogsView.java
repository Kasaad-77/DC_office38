package com.example.dc_office38;

import javafx.collections.FXCollections;
import javafx.event.ActionEvent;
import javafx.scene.control.*;

import javax.swing.text.TableView;

public class SystemLogsView {
    @javafx.fxml.FXML
    private DatePicker fromDatePicker;
    @javafx.fxml.FXML
    private TextField userIdTextField;
    @javafx.fxml.FXML
    private Button fetchLogsButton;
    @javafx.fxml.FXML
    private TableColumn timestampTC;
    @javafx.fxml.FXML
    private DatePicker toDatePicker;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private Label logsTitleLabel;
    @javafx.fxml.FXML
    private TableColumn userIdTC;
    @javafx.fxml.FXML
    private TableColumn actionTC;
    @javafx.fxml.FXML
    private Label statusLabel;
    @javafx.fxml.FXML
    private TableView logsTableView;


    @javafx.fxml.FXML
    public void handleBack(ActionEvent actionEvent) {
    }

    @javafx.fxml.FXML
    public void handleFetchLogs(ActionEvent actionEvent) {
    }
}
