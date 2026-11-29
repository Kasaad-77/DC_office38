package com.example.dc_office38.KhondokerAbdullah_2411686;
import javafx.event.ActionEvent;
import javafx.fxml.FXMLLoader;
import javafx.scene.Node;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Alert;
import javafx.stage.Stage;

import java.io.*;
import java.util.ArrayList;

public class Utility {

    public static void showAlert(String title, String content) {
        Alert alert = new Alert(Alert.AlertType.INFORMATION);
        alert.setTitle(title);
        alert.setHeaderText(null);
        alert.setContentText(content);
        alert.showAndWait();
    }

    public static void openFxml(ActionEvent event, String title, String fxmlFile) {
        try {
            FXMLLoader loader = new FXMLLoader(Utility.class.getResource(fxmlFile));
            Parent root = loader.load();
            Stage stage = (Stage) ((Node) event.getSource()).getScene().getWindow();
            stage.setScene(new Scene(root));
            stage.setTitle(title);
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            showAlert("Navigation Error", "Could not load view: " + fxmlFile);
        }
    }

    public static <T extends Serializable> void saveObject(String fileName, T object, boolean append) {
        File file = new File(fileName);
        try {
            if (file.exists() && file.length() > 0 && append) {
                FileOutputStream fos = new FileOutputStream(file, true);
                AppendableObjectOutputStream oos = new AppendableObjectOutputStream(fos);
                oos.writeObject(object);
                oos.close();
            } else {
                FileOutputStream fos = new FileOutputStream(file, false);
                ObjectOutputStream oos = new ObjectOutputStream(fos);
                oos.writeObject(object);
                oos.close();
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public static <T extends Serializable> void overwriteAllObjects(String fileName, ArrayList<T> list) {
        File file = new File(fileName);
        if (file.exists()) {
            file.delete();
        }
        for (T item : list) {
            saveObject(fileName, item, true);
        }
    }

    public static <T> ArrayList<T> loadObject(String fileName) {
        ArrayList<T> list = new ArrayList<>();
        File file = new File(fileName);
        if (!file.exists() || file.length() == 0) {
            return list;
        }
        try (ObjectInputStream in = new ObjectInputStream(new FileInputStream(file))) {
            while (true) {
                try {
                    @SuppressWarnings("unchecked")
                    T obj = (T) in.readObject();
                    list.add(obj);
                } catch (EOFException e) {
                    break;
                }
            }
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
        return list;
    }
}
