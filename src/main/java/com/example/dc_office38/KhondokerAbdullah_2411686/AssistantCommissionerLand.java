package com.example.dc_office38.KhondokerAbdullah_2411686;


import com.example.dc_office38.KhondokerAbdullah_2411686.nonuser.ServiceApplication;

import java.io.Serializable;
import java.util.ArrayList;

public class AssistantCommissionerLand extends User implements Serializable {
    private String circleName;

    public AssistantCommissionerLand(int userId, String name, String password, String circleName) {
        super(userId, name, "Assistant Commissioner (Land)", password);
        this.circleName = circleName;
    }

    @Override
    public String getDashboardFxmlPath() {
        return "ACLand_2411686/ACLandDashboardView.fxml";
    }

    public String getCircleName() {
        return circleName;
    }

    public void setCircleName(String circleName) {
        this.circleName = circleName;
    }

    // Goal-2: Register a Citizen in the DC Office application system
    public boolean registerCitizen(Citizen newCitizen) {
        ArrayList<Citizen> citizens = Utility.loadObject("CitizenData.bin");
        for (Citizen c : citizens) {
            if (c.getNid().equals(newCitizen.getNid()) || c.getUserId() == newCitizen.getUserId()) {
                return false;
            }
        }
        Utility.saveObject("CitizenData.bin", newCitizen, true);
        return true;
    }

    // Goal-3 & Goal-4: Search Citizen using identifying info (NID, Name, or ID)
    public ArrayList<Citizen> searchCitizens(String query) {
        ArrayList<Citizen> all = Utility.loadObject("CitizenData.bin");
        ArrayList<Citizen> result = new ArrayList<>();
        String q = query.trim().toLowerCase();
        for (Citizen c : all) {
            if (c.getNid().toLowerCase().contains(q)
                    || c.getName().toLowerCase().contains(q)
                    || String.valueOf(c.getUserId()).equals(q)) {
                result.add(c);
            }
        }
        return result;
    }

    // Goal-5: Review an application submitted by a Citizen
    public boolean reviewApplication(String applicationId, String remarks) {
        ArrayList<ServiceApplication> list = Utility.loadObject("ServiceApplicationData.bin");
        boolean updated = false;
        for (ServiceApplication app : list) {
            if (app.getApplicationId().equalsIgnoreCase(applicationId)) {
                app.setReviewRemarks(remarks);
                app.setStatus("Under Review");
                updated = true;
                break;
            }
        }
        if (updated) {
            Utility.overwriteAllObjects("ServiceApplicationData.bin", list);
        }
        return updated;
    }

    // Goal-6: Verify whether an application contains valid and complete information
    public boolean verifyApplication(String applicationId) {
        ArrayList<ServiceApplication> list = Utility.loadObject("ServiceApplicationData.bin");
        boolean updated = false;
        for (ServiceApplication app : list) {
            if (app.getApplicationId().equalsIgnoreCase(applicationId)) {
                app.setStatus("Verified");
                app.setReviewRemarks("Verified by AC (Land) - " + this.name);
                updated = true;
                break;
            }
        }
        if (updated) {
            Utility.overwriteAllObjects("ServiceApplicationData.bin", list);
        }
        return updated;
    }

    // Goal-7: Update the status of an application based on its processing stage
    public boolean updateApplicationStatus(String applicationId, String newStatus, String remarks) {
        ArrayList<ServiceApplication> list = Utility.loadObject("ServiceApplicationData.bin");
        boolean updated = false;
        for (ServiceApplication app : list) {
            if (app.getApplicationId().equalsIgnoreCase(applicationId)) {
                app.setStatus(newStatus);
                if (remarks != null && !remarks.isEmpty()) {
                    app.setReviewRemarks(remarks);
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

    // Goal-8: Search and view applications available in the system
    public ArrayList<ServiceApplication> searchApplications(String keyword, String statusFilter) {
        ArrayList<ServiceApplication> all = Utility.loadObject("ServiceApplicationData.bin");
        ArrayList<ServiceApplication> result = new ArrayList<>();
        String k = keyword == null ? "" : keyword.trim().toLowerCase();

        for (ServiceApplication app : all) {
            boolean matchesKeyword = k.isEmpty()
                    || app.getApplicationId().toLowerCase().contains(k)
                    || app.getCitizenNid().toLowerCase().contains(k)
                    || app.getApplicantName().toLowerCase().contains(k);
            boolean matchesStatus = statusFilter == null
                    || statusFilter.equals("All")
                    || app.getStatus().equalsIgnoreCase(statusFilter);
            if (matchesKeyword && matchesStatus) {
                result.add(app);
            }
        }
        return result;
    }
}
