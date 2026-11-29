package com.example.dc_office38.KhondokerAbdullah_2411686.nonuser;
import java.io.Serializable;
import java.time.LocalDate;

public class CitizenComplaint implements Serializable {
    private final String complaintRef;
    private final int citizenId;    // Foreign Field -> Citizen.userId
    private String applicationId;   // Optional Foreign Field
    private String category;
    private String subject;
    private String description;
    private String attachmentName;
    private LocalDate submissionDate;
    private String status;

    public CitizenComplaint(String complaintRef, int citizenId, String applicationId, String category,
                            String subject, String description, String attachmentName,
                            LocalDate submissionDate, String status) {
        this.complaintRef = complaintRef;
        this.citizenId = citizenId;
        this.applicationId = applicationId;
        this.category = category;
        this.subject = subject;
        this.description = description;
        this.attachmentName = attachmentName;
        this.submissionDate = submissionDate;
        this.status = status;
    }

    public String getComplaintRef() { return complaintRef; }
    public int getCitizenId() { return citizenId; }
    public String getApplicationId() { return applicationId; }
    public String getCategory() { return category; }
    public String getSubject() { return subject; }
    public String getDescription() { return description; }
    public String getAttachmentName() { return attachmentName; }
    public LocalDate getSubmissionDate() { return submissionDate; }
    public String getStatus() { return status; }
}
