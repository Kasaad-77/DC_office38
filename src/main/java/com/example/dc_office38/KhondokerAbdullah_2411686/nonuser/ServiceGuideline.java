package com.example.dc_office38.KhondokerAbdullah_2411686.nonuser;

import java.io.Serializable;

public class ServiceGuideline implements Serializable {
    private final String serviceCode;
    private String serviceName;
    private String category;
    private String eligibilityCriteria;
    private String requiredDocuments;
    private double feeAmount;
    private String estimatedProcessingTime;
    private String instructions;

    public ServiceGuideline(String serviceCode, String serviceName, String category, String eligibilityCriteria,
                            String requiredDocuments, double feeAmount, String estimatedProcessingTime,
                            String instructions) {
        this.serviceCode = serviceCode;
        this.serviceName = serviceName;
        this.category = category;
        this.eligibilityCriteria = eligibilityCriteria;
        this.requiredDocuments = requiredDocuments;
        this.feeAmount = feeAmount;
        this.estimatedProcessingTime = estimatedProcessingTime;
        this.instructions = instructions;
    }

    public String getServiceCode() { return serviceCode; }
    public String getServiceName() { return serviceName; }
    public String getCategory() { return category; }
    public String getEligibilityCriteria() { return eligibilityCriteria; }
    public String getRequiredDocuments() { return requiredDocuments; }
    public double getFeeAmount() { return feeAmount; }
    public String getEstimatedProcessingTime() { return estimatedProcessingTime; }
    public String getInstructions() { return instructions; }

    @Override
    public String toString() {
        return serviceName + " (" + category + ")";
    }
}
