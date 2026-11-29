package com.example.dc_office38.shahara2420955.model_class;

import java.time.LocalDate;

public class mutationrequest {
    private Integer applicantsname;
    private String requestid;
    private String landid;
    private LocalDate date;

    public mutationrequest(Integer applicantsname, String requestid, String landid, LocalDate date) {
        this.applicantsname = applicantsname;
        this.requestid = requestid;
        this.landid = landid;
        this.date = date;
    }


    public Integer getApplicantsname() {
        return applicantsname;
    }

    public void setApplicantsname(Integer applicantsname) {
        this.applicantsname = applicantsname;
    }

    public String getRequestid() {
        return requestid;
    }

    public void setRequestid(String requestid) {
        this.requestid = requestid;
    }

    public String getLandid() {
        return landid;
    }

    public void setLandid(String landid) {
        this.landid = landid;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }


    @Override
    public String toString() {
        return "mutationrequest{" +
                "applicantsname=" + applicantsname +
                ", requestid='" + requestid + '\'' +
                ", landid='" + landid + '\'' +
                ", date=" + date +
                '}';
    }
}
