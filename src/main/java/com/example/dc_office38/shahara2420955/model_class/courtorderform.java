package com.example.dc_office38.shahara2420955.model_class;

import java.time.LocalDate;

public class courtorderform {
    private Integer orderid,caseid;
    private LocalDate orderdate;

    public courtorderform(Integer orderid, Integer caseid, LocalDate orderdate) {
        this.orderid = orderid;
        this.caseid = caseid;
        this.orderdate = orderdate;
    }


    public Integer getOrderid() {
        return orderid;
    }

    public void setOrderid(Integer orderid) {
        this.orderid = orderid;
    }

    public Integer getCaseid() {
        return caseid;
    }

    public void setCaseid(Integer caseid) {
        this.caseid = caseid;
    }

    public LocalDate getOrderdate() {
        return orderdate;
    }

    public void setOrderdate(LocalDate orderdate) {
        this.orderdate = orderdate;
    }


    @Override
    public String toString() {
        return "courtorderform{" +
                "orderid=" + orderid +
                ", caseid=" + caseid +
                ", orderdate=" + orderdate +
                '}';
    }
}
