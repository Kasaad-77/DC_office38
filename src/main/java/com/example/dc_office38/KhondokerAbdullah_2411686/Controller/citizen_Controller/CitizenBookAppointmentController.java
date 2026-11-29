package com.example.dc_office38.KhondokerAbdullah_2411686.Controller.citizen_Controller;


import com.example.dc_office38.KhondokerAbdullah_2411686.SessionManager;
import com.example.dc_office38.KhondokerAbdullah_2411686.Utility;
import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.AppointmentBooking;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.scene.control.ComboBox;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Random;

public class CitizenBookAppointmentController {
    @FXML
    private ComboBox<String> serviceComboBox;
    @FXML
    private ComboBox<String> officeLocationComboBox;
    @FXML
    private DatePicker appointmentDatePicker;
    @FXML
    private ComboBox<String> timeSlotComboBox;
    @FXML
    private TextField contactField;

    @FXML
    public void initialize() {
        serviceComboBox.getItems().addAll("Land Mutation Hearing", "Khatian Verification", "Revenue Query", "General Inquiry");
        officeLocationComboBox.getItems().addAll(
                "DC Office Main Building, Dhaka",
                "AC (Land) Office - Dhanmondi Circle",
                "AC (Land) Office - Mirpur Circle"
        );
        timeSlotComboBox.getItems().addAll(
                "10:00 AM - 10:30 AM",
                "11:00 AM - 11:30 AM",
                "12:00 PM - 12:30 PM",
                "03:00 PM - 03:30 PM"
        );
        contactField.setText(SessionManager.loggedInCitizen.getMobileNumber());
    }

    @FXML
    public void confirmAppointmentOnAction(ActionEvent event) {
        String service = serviceComboBox.getValue();
        String location = officeLocationComboBox.getValue();
        LocalDate date = appointmentDatePicker.getValue();
        String slot = timeSlotComboBox.getValue();
        String contact = contactField.getText().trim();

        if (service == null || location == null || date == null || slot == null || contact.isEmpty()) {
            Utility.showAlert("Validation Error", "Please complete all appointment fields.");
            return;
        }
        if (date.isBefore(LocalDate.now())) {
            Utility.showAlert("Validation Error", "Appointment date cannot be in the past.");
            return;
        }

        // Check slot availability
        ArrayList<AppointmentBooking> existing = Utility.loadObject("AppointmentBookingData.bin");
        for (AppointmentBooking ab : existing) {
            if (ab.getOfficeLocation().equals(location)
                    && ab.getAppointmentDate().equals(date)
                    && ab.getTimeSlot().equals(slot)) {
                Utility.showAlert("Slot Unavailable", "This time slot is already booked. Please choose another slot.");
                return;
            }
        }

        String ref = "APT-" + (100 + new Random().nextInt(900));
        AppointmentBooking booking = new AppointmentBooking(
                ref, SessionManager.loggedInCitizen.getUserId(), service, location, date, slot, contact, "Confirmed"
        );
        SessionManager.loggedInCitizen.bookAppointment(booking);
        Utility.showAlert("Appointment Confirmed",
                "Reference: " + ref + "\nLocation: " + location + "\nDate: " + date + " (" + slot + ")");
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }

    @FXML
    public void backOnAction(ActionEvent event) {
        Utility.openFxml(event, "Citizen Dashboard", "Citizen_2411686/CitizenDashboardView.fxml");
    }
}
