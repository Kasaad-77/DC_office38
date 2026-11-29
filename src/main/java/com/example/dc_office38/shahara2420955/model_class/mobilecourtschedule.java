package com.example.dc_office38.shahara2420955.model_class;

import java.time.LocalDate;

public class mobilecourtschedule {
    private String location;
    private String magistratename;
    private LocalDate courtdate;
    private String courttime;


    public mobilecourtschedule(String location, String magistratename, LocalDate courtdate, String courttime) {
        this.location = location;
        this.magistratename = magistratename;
        this.courtdate = courtdate;
        this.courttime = courttime;
    }


    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getMagistratename() {
        return magistratename;
    }

    public void setMagistratename(String magistratename) {
        this.magistratename = magistratename;
    }

    public LocalDate getCourtdate() {
        return courtdate;
    }

    public void setCourtdate(LocalDate courtdate) {
        this.courtdate = courtdate;
    }

    public String getCourttime() {
        return courttime;
    }

    public void setCourttime(String courttime) {
        this.courttime = courttime;
    }


    @Override
    public String toString() {
        return "mobilecourtschedule{" +
                "location='" + location + '\'' +
                ", magistratename='" + magistratename + '\'' +
                ", courtdate=" + courtdate +
                ", courttime='" + courttime + '\'' +
                '}';
    }
}
