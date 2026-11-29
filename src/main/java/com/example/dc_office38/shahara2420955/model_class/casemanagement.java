package com.example.dc_office38.shahara2420955.model_class;

public class casemanagement {
    private Integer caseid;
    private String casetitle;
    private String defendant,status;


    public casemanagement(String status, String defendant, String casetitle, Integer caseid) {
        this.status = status;
        this.defendant = defendant;
        this.casetitle = casetitle;
        this.caseid = caseid;
    }


    public Integer getCaseid() {
        return caseid;
    }

    public void setCaseid(Integer caseid) {
        this.caseid = caseid;
    }

    public String getCasetitle() {
        return casetitle;
    }

    public void setCasetitle(String casetitle) {
        this.casetitle = casetitle;
    }

    public String getDefendant() {
        return defendant;
    }

    public void setDefendant(String defendant) {
        this.defendant = defendant;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }


    @Override
    public String toString() {
        return "casemanagement{" +
                "caseid=" + caseid +
                ", casetitle='" + casetitle + '\'' +
                ", defendant='" + defendant + '\'' +
                ", status='" + status + '\'' +
                '}';
    }
}
