package com.example.dc_office38.shahara2420955.model_class;

public class landdispute {
    private Integer disputeid;
    private String landid;
    private String compliantname;


    public landdispute(Integer disputeid, String landid, String compliantname) {
        this.disputeid = disputeid;
        this.landid = landid;
        this.compliantname = compliantname;
    }


    public Integer getDisputeid() {
        return disputeid;
    }

    public void setDisputeid(Integer disputeid) {
        this.disputeid = disputeid;
    }

    public String getLandid() {
        return landid;
    }

    public void setLandid(String landid) {
        this.landid = landid;
    }

    public String getCompliantname() {
        return compliantname;
    }

    public void setCompliantname(String compliantname) {
        this.compliantname = compliantname;
    }


    @Override
    public String toString() {
        return "landdispute{" +
                "disputeid=" + disputeid +
                ", landid='" + landid + '\'' +
                ", compliantname='" + compliantname + '\'' +
                '}';
    }
}
