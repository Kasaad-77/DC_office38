package com.example.dc_office38.KhondokerAbdullah_2411686;



import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceApplication;

import java.io.Serializable;
import java.util.ArrayList;

public class Citizen extends User implements Serializable {
    private final String nid;
    private String mobileNumber;
    private String address;

    public Citizen(int userId, String name, String password, String nid, String mobileNumber, String address) {
        super(userId, name, "Citizen", password);
        this.nid = nid;
        this.mobileNumber = mobileNumber;
        this.address = address;
    }

    @Override
    public String getDashboardFxmlPath() {
        return "Citizen_2411686/CitizenDashboardView.fxml";
    }

    public String getNid() {
        return nid;
    }

    public String getMobileNumber() {
        return mobileNumber;
    }

    public void setMobileNumber(String mobileNumber) {
        this.mobileNumber = mobileNumber;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    // Goal-1: Submit Citizen Service Application
    public void submitServiceApplication(ServiceApplication app) {
        Utility.saveObject("ServiceApplicationData.bin", app, true);
    }

    // Goal-2: Track Application Status
    public ServiceApplication trackApplication(String applicationId) {
        ArrayList<ServiceApplication> list = Utility.loadObject("ServiceApplicationData.bin");
        for (ServiceApplication app : list) {
            if (app.getApplicationId().equalsIgnoreCase(applicationId) && app.getCitizenId() == this.userId) {
                return app;
            }
        }
        return null;
    }

    // Goal-4: Upload Additional Documents for an Application
    public boolean uploadAdditionalDocument(String applicationId, String docName) {
        ArrayList<ServiceApplication> list = Utility.loadObject("ServiceApplicationData.bin");
        boolean updated = false;
        for (ServiceApplication app : list) {
            if (app.getApplicationId().equalsIgnoreCase(applicationId) && app.getCitizenId() == this.userId) {
                String existing = app.getAttachedDocuments();
                if (existing == null || existing.isEmpty()) {
                    app.setAttachedDocuments(docName);
                } else {
                    app.setAttachedDocuments(existing + ", " + docName);
                }
                updated = true;
                break;
            }
        }
        if (updated) {
            Utility.overwriteAllObjects("ServiceApplicationData.bin", list);
        }
        return updated;
    }

    // Goal-5: Pay Applicable Service Fee and View Receipt
    public boolean payServiceFee(String applicationId, FeePaymentReceipt receipt) {
        ArrayList<ServiceApplication> list = Utility.loadObject("ServiceApplicationData.bin");
        boolean found = false;
        for (ServiceApplication app : list) {
            if (app.getApplicationId().equalsIgnoreCase(applicationId) && app.getCitizenId() == this.userId) {
                app.setPaymentStatus("Paid");
                found = true;
                break;
            }
        }
        if (found) {
            Utility.overwriteAllObjects("ServiceApplicationData.bin", list);
            Utility.saveObject("FeePaymentReceiptData.bin", receipt, true);
        }
        return found;
    }

    // Goal-6: Request Correction or Reconsideration
    public void submitCorrectionRequest(CorrectionRequest req) {
        Utility.saveObject("CorrectionRequestData.bin", req, true);
    }

    // Goal-7: Book an Appointment at the DC Office
    public void bookAppointment(AppointmentBooking booking) {
        Utility.saveObject("AppointmentBookingData.bin", booking, true);
    }

    // Goal-8: Submit a Complaint or Service Feedback
    public void submitComplaint(CitizenComplaint complaint) {
        Utility.saveObject("CitizenComplaintData.bin", complaint, true);
    }

    @Override
    public String toString() {
        return "Citizen{" +
                "userId=" + userId +
                ", name='" + name + '\'' +
                ", nid='" + nid + '\'' +
                ", mobileNumber='" + mobileNumber + '\'' +
                ", address='" + address + '\'' +
                "}";
    }
}
