package org.techhub.model;

public class User {

    private String name;
    private String plan;
    private int amountPaid;

    public User(String name, String plan, int amountPaid) {
        this.name = name;
        this.plan = plan;
        this.amountPaid = amountPaid;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getPlan() {
        return plan;
    }

    public void setPlan(String plan) {
        this.plan = plan;
    }

    public int getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(int amountPaid) {
        this.amountPaid = amountPaid;
    }
}