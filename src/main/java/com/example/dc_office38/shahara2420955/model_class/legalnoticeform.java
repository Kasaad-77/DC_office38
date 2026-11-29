package com.example.dc_office38.shahara2420955.model_class;

import java.time.LocalDate;

public class legalnoticeform {
    private String noticeid;
    private LocalDate issuedate;
    private String recipientname;
    private String address;


    public legalnoticeform(String noticeid, LocalDate issuedate, String recipientname, String address) {
        this.noticeid = noticeid;
        this.issuedate = issuedate;
        this.recipientname = recipientname;
        this.address = address;
    }


    public String getNoticeid() {
        return noticeid;
    }

    public void setNoticeid(String noticeid) {
        this.noticeid = noticeid;
    }

    public LocalDate getIssuedate() {
        return issuedate;
    }

    public void setIssuedate(LocalDate issuedate) {
        this.issuedate = issuedate;
    }

    public String getRecipientname() {
        return recipientname;
    }

    public void setRecipientname(String recipientname) {
        this.recipientname = recipientname;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }


    @Override
    public String toString() {
        return "legalnoticeform{" +
                "noticeid='" + noticeid + '\'' +
                ", issuedate=" + issuedate +
                ", recipientname='" + recipientname + '\'' +
                ", address='" + address + '\'' +
                '}';
    }
}
