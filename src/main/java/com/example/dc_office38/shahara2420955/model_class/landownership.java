package com.example.dc_office38.shahara2420955.model_class;

import java.time.LocalDate;

public class landownership {
    private String landid;
    private String ownername;
    private Integer nationalid;
    private String ownershipdate;


    public landownership(String landid, String ownername, Integer nationalid, String ownershipdate) {
        this.landid = landid;
        this.ownername = ownername;
        this.nationalid = nationalid;
        this.ownershipdate = ownershipdate;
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

    public Integer getNationalid() {
        return nationalid;
    }

    public void setNationalid(Integer nationalid) {
        this.nationalid = nationalid;
    }

    public String getOwnershipdate() {
        return ownershipdate;
    }

    public void setOwnershipdate(String ownershipdate) {
        this.ownershipdate = ownershipdate;
    }


    @Override
    public String toString() {
        return "landownership{" +
                "landid='" + landid + '\'' +
                ", ownername='" + ownername + '\'' +
                ", nationalid=" + nationalid +
                ", ownershipdate='" + ownershipdate + '\'' +
                '}';
    }
}


