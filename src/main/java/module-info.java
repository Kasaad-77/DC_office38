module com.example.dc_office38 {
    requires javafx.controls;
    requires javafx.fxml;
    requires java.desktop;


    opens com.example.dc_office38 to javafx.fxml;
    exports com.example.dc_office38;
    exports com.example.dc_office38.shahara2420955.Controller.executive_magistrate;
    opens com.example.dc_office38.shahara2420955.Controller.executive_magistrate to javafx.fxml;
    exports com.example.dc_office38.shahara2420955.Controller.land_officer;
    opens com.example.dc_office38.shahara2420955.Controller.land_officer to javafx.fxml;
}