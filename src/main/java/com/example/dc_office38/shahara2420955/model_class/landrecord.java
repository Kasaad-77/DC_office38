package com.example.dc_office38.shahara2420955.model_class;

public class landrecord {
    private String landid;
    private String ownername;
    private String location;
    private String searchland;


    public landrecord(String landid, String ownername, String location, String searchland) {
        this.landid = landid;
        this.ownername = ownername;
        this.location = location;
        this.searchland = searchland;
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

    public String getSearchland() {
        return searchland;
    }

    public void setSearchland(String searchland) {
        this.searchland = searchland;
    }


    @Override
    public String toString() {
        return "landrecord{" +
                "landid='" + landid + '\'' +
                ", ownername='" + ownername + '\'' +
                ", location='" + location + '\'' +
                ", searchland='" + searchland + '\'' +
                '}';
    }
}
