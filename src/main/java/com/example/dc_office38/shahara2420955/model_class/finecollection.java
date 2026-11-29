package com.example.dc_office38.shahara2420955.model_class;

public class finecollection {
    private Integer fineid,amount;
    private String caseid;
    private String personname;
    private String paymentstatus;


    public finecollection(Integer fineid, Integer amount, String caseid, String personname, String paymentstatus) {
        this.fineid = fineid;
        this.amount = amount;
        this.caseid = caseid;
        this.personname = personname;
        this.paymentstatus = paymentstatus;
    }


    public Integer getFineid() {
        return fineid;
    }

    public void setFineid(Integer fineid) {
        this.fineid = fineid;
    }

    public Integer getAmount() {
        return amount;
    }

    public void setAmount(Integer amount) {
        this.amount = amount;
    }

    public String getCaseid() {
        return caseid;
    }

    public void setCaseid(String caseid) {
        this.caseid = caseid;
    }

    public String getPersonname() {
        return personname;
    }

    public void setPersonname(String personname) {
        this.personname = personname;
    }

    public String getPaymentstatus() {
        return paymentstatus;
    }

    public void setPaymentstatus(String paymentstatus) {
        this.paymentstatus = paymentstatus;
    }


    @Override
    public String toString() {
        return "finecollection{" +
                "fineid=" + fineid +
                ", amount=" + amount +
                ", caseid='" + caseid + '\'' +
                ", personname='" + personname + '\'' +
                ", paymentstatus='" + paymentstatus + '\'' +
                '}';
    }
}
