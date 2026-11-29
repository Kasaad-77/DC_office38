package com.example.dc_office38.shahara2420955.model_class;

import java.time.LocalDate;

public class landapplication {
    private String applicationid;
    private String applicantname;
    private LocalDate date;


    public landapplication(String applicationid, String applicantname, LocalDate date) {
        this.applicationid = applicationid;
        this.applicantname = applicantname;
        this.date = date;
    }


    public String getApplicationid() {
        return applicationid;
    }

    public void setApplicationid(String applicationid) {
        this.applicationid = applicationid;
    }

    public String getApplicantname() {
        return applicantname;
    }

    public void setApplicantname(String applicantname) {
        this.applicantname = applicantname;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }


    @Override
    public String toString() {
        return "landapplication{" +
                "applicationid='" + applicationid + '\'' +
                ", applicantname='" + applicantname + '\'' +
                ", date=" + date +
                '}';
    }
}


