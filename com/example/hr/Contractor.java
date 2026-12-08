package com.example.hr;

public class Contractor implements Payable{
    private String name;
    private double hourlyPay;
    private int hours;
    public Contractor(String name,double hourlyPay,int hours){
        this.name=name;
        this.hourlyPay=hourlyPay;
        this.hours=hours;
    }
    public String getName(){
        return name;
    }
    public double monthlyPay(){
        return hourlyPay*hours;
    }
}
