package com.example.dc_office38.KhondokerAbdullah_2411686.nonuser;
import java.io.Serializable;
import java.time.LocalDate;

public class CorrectionRequest implements Serializable {
    private final String requestId;
    private final String applicationId; // Foreign Field -> ServiceApplication.applicationId
    private final int citizenId;        // Foreign Field -> Citizen.userId
    private String requestType;
    private String reasonDescription;
    private String evidenceDocument;
    private LocalDate requestDate;
    private String requestStatus;

    public CorrectionRequest(String requestId, String applicationId, int citizenId, String requestType,
                             String reasonDescription, String evidenceDocument, LocalDate requestDate,
                             String requestStatus) {
        this.requestId = requestId;
        this.applicationId = applicationId;
        this.citizenId = citizenId;
        this.requestType = requestType;
        this.reasonDescription = reasonDescription;
        this.evidenceDocument = evidenceDocument;
        this.requestDate = requestDate;
        this.requestStatus = requestStatus;
    }

    public String getRequestId() { return requestId; }
    public String getApplicationId() { return applicationId; }
    public int getCitizenId() { return citizenId; }
    public String getRequestType() { return requestType; }
    public String getReasonDescription() { return reasonDescription; }
    public String getEvidenceDocument() { return evidenceDocument; }
    public LocalDate getRequestDate() { return requestDate; }
    public String getRequestStatus() { return requestStatus; }
}
