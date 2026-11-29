package com.example.dc_office38.shahara2420955.model_class;

import java.time.LocalDate;

public class investigationreport {
    private Integer   reportid;
    private String caseid ;
    private String investigatiorname;
    private LocalDate reportdate;


    public investigationreport(Integer reportid, String caseid, String investigatiorname, LocalDate reportdate) {
        this.reportid = reportid;
        this.caseid = caseid;
        this.investigatiorname = investigatiorname;
        this.reportdate = reportdate;
    }


    public Integer getReportid() {
        return reportid;
    }

    public void setReportid(Integer reportid) {
        this.reportid = reportid;
    }

    public String getCaseid() {
        return caseid;
    }

    public void setCaseid(String caseid) {
        this.caseid = caseid;
    }

    public String getInvestigatiorname() {
        return investigatiorname;
    }

    public void setInvestigatiorname(String investigatiorname) {
        this.investigatiorname = investigatiorname;
    }

    public LocalDate getReportdate() {
        return reportdate;
    }

    public void setReportdate(LocalDate reportdate) {
        this.reportdate = reportdate;
    }


    @Override
    public String toString() {
        return "investigationreport{" +
                "reportid=" + reportid +
                ", caseid='" + caseid + '\'' +
                ", investigatiorname='" + investigatiorname + '\'' +
                ", reportdate=" + reportdate +
                '}';
    }
}
