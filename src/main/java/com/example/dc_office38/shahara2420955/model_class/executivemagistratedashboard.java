package com.example.dc_office38.shahara2420955.model_class;

public class executivemagistratedashboard {
    private String totalcases;
    private String pendingcases;


    public executivemagistratedashboard(String totalcases, String pendingcases) {
        this.totalcases = totalcases;
        this.pendingcases = pendingcases;
    }


    public String getTotalcases() {
        return totalcases;
    }

    public void setTotalcases(String totalcases) {
        this.totalcases = totalcases;
    }

    public String getPendingcases() {
        return pendingcases;
    }

    public void setPendingcases(String pendingcases) {
        this.pendingcases = pendingcases;
    }


    @Override
    public String toString() {
        return "executivemagistratedashboard{" +
                "totalcases='" + totalcases + '\'' +
                ", pendingcases='" + pendingcases + '\'' +
                '}';
    }
}
