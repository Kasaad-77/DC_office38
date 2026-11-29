package com.example.dc_office38.KhondokerAbdullah_2411686.nonuser;
import java.io.Serializable;
import java.time.LocalDate;

public class AppointmentBooking implements Serializable {
    private final String appointmentRef;
    private final int citizenId; // Foreign Field -> Citizen.userId
    private String serviceName;
    private String officeLocation;
    private LocalDate appointmentDate;
    private String timeSlot;
    private String contactInfo;
    private String status;

    public AppointmentBooking(String appointmentRef, int citizenId, String serviceName, String officeLocation,
                              LocalDate appointmentDate, String timeSlot, String contactInfo, String status) {
        this.appointmentRef = appointmentRef;
        this.citizenId = citizenId;
        this.serviceName = serviceName;
        this.officeLocation = officeLocation;
        this.appointmentDate = appointmentDate;
        this.timeSlot = timeSlot;
        this.contactInfo = contactInfo;
        this.status = status;
    }

    public String getAppointmentRef() { return appointmentRef; }
    public int getCitizenId() { return citizenId; }
    public String getServiceName() { return serviceName; }
    public String getOfficeLocation() { return officeLocation; }
    public LocalDate getAppointmentDate() { return appointmentDate; }
    public String getTimeSlot() { return timeSlot; }
    public String getContactInfo() { return contactInfo; }
    public String getStatus() { return status; }
}
