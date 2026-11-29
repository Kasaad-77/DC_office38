package com.example.dc_office38.shahara2420955.model_class;

import java.time.LocalDate;

public class complaintreview {
    private Integer complaintid;
    private String complainantname,complainttype;
    private LocalDate date;


    public complaintreview(Integer complaintid, String complainantname, String complainttype, LocalDate date) {
        this.complaintid = complaintid;
        this.complainantname = complainantname;
        this.complainttype = complainttype;
        this.date = date;
    }


    public Integer getComplaintid() {
        return complaintid;
    }

    public void setComplaintid(Integer complaintid) {
        this.complaintid = complaintid;
    }

    public String getComplainantname() {
        return complainantname;
    }

    public void setComplainantname(String complainantname) {
        this.complainantname = complainantname;
    }

    public String getComplainttype() {
        return complainttype;
    }

    public void setComplainttype(String complainttype) {
        this.complainttype = complainttype;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }


    @Override
    public String toString() {
        return "complaintreview{" +
                "complaintid=" + complaintid +
                ", complainantname='" + complainantname + '\'' +
                ", complainttype='" + complainttype + '\'' +
                ", date=" + date +
                '}';
    }
}
