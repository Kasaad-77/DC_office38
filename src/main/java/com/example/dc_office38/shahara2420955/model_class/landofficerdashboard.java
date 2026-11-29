package com.example.dc_office38.shahara2420955.model_class;

public class landofficerdashboard {
    private String totallandrecord;
    private String pendingapplication;


    public landofficerdashboard(String totallandrecord, String pendingapplication) {
        this.totallandrecord = totallandrecord;
        this.pendingapplication = pendingapplication;
    }


    public String getTotallandrecord() {
        return totallandrecord;
    }

    public void setTotallandrecord(String totallandrecord) {
        this.totallandrecord = totallandrecord;
    }

    public String getPendingapplication() {
        return pendingapplication;
    }

    public void setPendingapplication(String pendingapplication) {
        this.pendingapplication = pendingapplication;
    }


    @Override
    public String toString() {
        return "landofficerdashboard{" +
                "totallandrecord='" + totallandrecord + '\'' +
                ", pendingapplication='" + pendingapplication + '\'' +
                '}';
    }
}
