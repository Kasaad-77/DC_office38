package com.example.dc_office38;

import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;

import java.util.ArrayList;

public class IssueCertifiedCopyView {
    @javafx.fxml.FXML
    private TextField applicantNameTextField;
    @javafx.fxml.FXML
    private Label outputLabel;
    @javafx.fxml.FXML
    private Label issueCertifiedCopyLabel;
    @javafx.fxml.FXML
    private TextField recordFileNoTextField;
    @javafx.fxml.FXML
    private TextField numberOfCopiesTextField;
    @javafx.fxml.FXML
    private Label feePerCopyLabel;
    @javafx.fxml.FXML
    private Label applicantNameLabel;
    @javafx.fxml.FXML
    private Label numberOfCopiesLabel;
    @javafx.fxml.FXML
    private Button issueCopyButton;
    @javafx.fxml.FXML
    private Button backButton;
    @javafx.fxml.FXML
    private Label recordFileNoLabel;
    @javafx.fxml.FXML
    private TextField feePerCopyTextField;

    ArrayList<String> issuedCopiesList = new ArrayList<>();

    @FXML
    public void initialize() {
        outputLabel.setText("Fill in the details to issue a certified copy.");
    }
    }

    @javafx.fxml.FXML
    public void backButtonOnAction(ActionEvent Object actionEvent;
        actionEvent) {
    }

    @javafx.fxml.FXML
    public void issueCopyButtonOnAction(ActionEvent actionEvent) {
    }
}
