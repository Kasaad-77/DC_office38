package com.example.dc_office38.KhondokerAbdullah_2411686;

import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.File;
import java.io.IOException;

public class DCOfficeApplication extends Application {
    @Override
    public void start(Stage stage) throws IOException {
        File citizenFile = new File("CitizenData.bin");
        if (!citizenFile.exists()) {
            DummyDataGenerator.generateAllDummyData();
        }

        FXMLLoader fxmlLoader = new FXMLLoader(DCOfficeApplication.class.getResource("LoginView.fxml"));
        Scene scene = new Scene(fxmlLoader.load());
        stage.setTitle("DC Office Operations Management System");
        stage.setScene(scene);
        stage.show();
    }
}
