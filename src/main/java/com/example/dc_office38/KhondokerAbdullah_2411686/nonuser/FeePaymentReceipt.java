package com.example.dc_office38.KhondokerAbdullah_2411686.nonuser;

import java.io.Serializable;
import java.time.LocalDate;

public class FeePaymentReceipt implements Serializable {
    private final String transactionRef;
    private final String applicationId; // Foreign Field -> ServiceApplication.applicationId
    private final int citizenId;        // Foreign Field -> Citizen.userId
    private String paymentMethod;
    private double amountPaid;
    private LocalDate paymentDate;
    private String paymentStatus;

    public FeePaymentReceipt(String transactionRef, String applicationId, int citizenId,
                             String paymentMethod, double amountPaid, LocalDate paymentDate, String paymentStatus) {
        this.transactionRef = transactionRef;
        this.applicationId = applicationId;
        this.citizenId = citizenId;
        this.paymentMethod = paymentMethod;
        this.amountPaid = amountPaid;
        this.paymentDate = paymentDate;
        this.paymentStatus = paymentStatus;
    }

    public String getTransactionRef() { return transactionRef; }
    public String getApplicationId() { return applicationId; }
    public int getCitizenId() { return citizenId; }
    public String getPaymentMethod() { return paymentMethod; }
    public double getAmountPaid() { return amountPaid; }
    public LocalDate getPaymentDate() { return paymentDate; }
    public String getPaymentStatus() { return paymentStatus; }
}
