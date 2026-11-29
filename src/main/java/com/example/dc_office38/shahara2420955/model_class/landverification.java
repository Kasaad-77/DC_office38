package com.example.dc_office38.shahara2420955.model_class;

import java.time.LocalDate;

public class landverification {
    private String landid;
    private String ownername;
    private String location;
    private LocalDate verificationdate;
    private String verificationstatus;


    public landverification(String landid, String ownername, String location, LocalDate verificationdate, String verificationstatus) {
        this.landid = landid;
        this.ownername = ownername;
        this.location = location;
        this.verificationdate = verificationdate;
        this.verificationstatus = verificationstatus;
    }


    public String getLandid() {
        return landid;
    }

    public void setLandid(String landid) {
        this.landid = landid;
    }

    public String getOwnername() {
        return ownername;
    }

    public void setOwnername(String ownername) {
        this.ownername = ownername;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public LocalDate getVerificationdate() {
        return verificationdate;
    }

    public void setVerificationdate(LocalDate verificationdate) {
        this.verificationdate = verificationdate;
    }

    public String getVerificationstatus() {
        return verificationstatus;
    }

    public void setVerificationstatus(String verificationstatus) {
        this.verificationstatus = verificationstatus;
    }


    @Override
    public String toString() {
        return "landverification{" +
                "landid='" + landid + '\'' +
                ", ownername='" + ownername + '\'' +
                ", location='" + location + '\'' +
                ", verificationdate=" + verificationdate +
                ", verificationstatus='" + verificationstatus + '\'' +
                '}';
    }
}
