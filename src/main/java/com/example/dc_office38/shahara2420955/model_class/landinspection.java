package com.example.dc_office38.shahara2420955.model_class;

public class landinspection {
    private Integer inspectionid;
    private String inspectorname;
    private String landid;


    public landinspection(Integer inspectionid, String inspectorname, String landid) {
        this.inspectionid = inspectionid;
        this.inspectorname = inspectorname;
        this.landid = landid;
    }


    public Integer getInspectionid() {
        return inspectionid;
    }

    public void setInspectionid(Integer inspectionid) {
        this.inspectionid = inspectionid;
    }

    public String getInspectorname() {
        return inspectorname;
    }

    public void setInspectorname(String inspectorname) {
        this.inspectorname = inspectorname;
    }

    public String getLandid() {
        return landid;
    }

    public void setLandid(String landid) {
        this.landid = landid;
    }


    @Override
    public String toString() {
        return "landinspection{" +
                "inspectionid=" + inspectionid +
                ", inspectorname='" + inspectorname + '\'' +
                ", landid='" + landid + '\'' +
                '}';
    }
}
