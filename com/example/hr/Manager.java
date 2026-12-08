package com.example.hr;

public class Manager extends Employee {
    double bonus;
    public Manager(String name,double salary){
        super(name,salary);
    }
    @Override 
    public double getSalary(){
        return salary+bonus;
    }
    @Override 
    public String role(){
        return "经理";
    }
    @Override 
    public double monthlyPay(){
        return super.monthlyPay()+bonus;
    }
    @Override 
    public String payInfo(){
        return "工资："+monthlyPay()+"奖金："+bonus;
    }
}
