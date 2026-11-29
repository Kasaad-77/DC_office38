package com.example.dc_office38.KhondokerAbdullah_2411686.nonuser;
import java.io.Serializable;
import java.time.LocalDate;

public class ServiceApplication implements Serializable {
    private final String applicationId;
    private final int citizenId; // Foreign Field -> Citizen.userId
    private String citizenNid;   // Foreign Field -> Citizen.nid
    private String applicantName;
    private String contactPhone;
    private String serviceType;
    private String details;
    private String attachedDocuments;
    private LocalDate submissionDate;
    private String status; // Submitted, Pending, Under Review, Verified, Approved, Rejected
    private double payableFee;
    private String paymentStatus; // Unpaid, Paid
    private String reviewRemarks;

    public ServiceApplication(String applicationId, int citizenId, String citizenNid, String applicantName,
                              String contactPhone, String serviceType, String details, String attachedDocuments,
                              LocalDate submissionDate, String status, double payableFee, String paymentStatus,
                              String reviewRemarks) {
        this.applicationId = applicationId;
        this.citizenId = citizenId;
        this.citizenNid = citizenNid;
        this.applicantName = applicantName;
        this.contactPhone = contactPhone;
        this.serviceType = serviceType;
        this.details = details;
        this.attachedDocuments = attachedDocuments;
        this.submissionDate = submissionDate;
        this.status = status;
        this.payableFee = payableFee;
        this.paymentStatus = paymentStatus;
        this.reviewRemarks = reviewRemarks;
    }

    public String getApplicationId() { return applicationId; }
    public int getCitizenId() { return citizenId; }
    public String getCitizenNid() { return citizenNid; }
    public void setCitizenNid(String citizenNid) { this.citizenNid = citizenNid; }
    public String getApplicantName() { return applicantName; }
    public void setApplicantName(String applicantName) { this.applicantName = applicantName; }
    public String getContactPhone() { return contactPhone; }
    public void setContactPhone(String contactPhone) { this.contactPhone = contactPhone; }
    public String getServiceType() { return serviceType; }
    public void setServiceType(String serviceType) { this.serviceType = serviceType; }
    public String getDetails() { return details; }
    public void setDetails(String details) { this.details = details; }
    public String getAttachedDocuments() { return attachedDocuments; }
    public void setAttachedDocuments(String attachedDocuments) { this.attachedDocuments = attachedDocuments; }
    public LocalDate getSubmissionDate() { return submissionDate; }
    public void setSubmissionDate(LocalDate submissionDate) { this.submissionDate = submissionDate; }
    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }
    public double getPayableFee() { return payableFee; }
    public void setPayableFee(double payableFee) { this.payableFee = payableFee; }
    public String getPaymentStatus() { return paymentStatus; }
    public void setPaymentStatus(String paymentStatus) { this.paymentStatus = paymentStatus; }
    public String getReviewRemarks() { return reviewRemarks; }
    public void setReviewRemarks(String reviewRemarks) { this.reviewRemarks = reviewRemarks; }

    @Override
    public String toString() {
        return applicationId + " - " + serviceType + " (" + status + ")";
    }
}
