package com.example.hr;
import java.time.LocalDate;
public class Employee extends Person implements Payable{
    protected double salary;
    private final int id;
    private LocalDate hireDate;
    private static int num=1;
    private Status status=Status.ACTIVE;
    public Employee(String name,double salary,LocalDate hireDate){
        super(name);
        this.salary = salary;
        this.id = num++;
        this.hireDate = hireDate;
    }
    public Employee(String name,double salary){
        this(name,salary,LocalDate.now());
    }
    public void raiseSalary(double byPercent){
        if(byPercent<0)throw new IllegalArgumentException("数据错误");
        salary*=(byPercent+100)/100;
    }
    public double getSalary() {
        return salary;
    }
    public int getId(){
        return id;
    }
    public LocalDate getDate(){
        return hireDate;
    }
    public void resign(){
        this.status=Status.RESIGNED;
    }
    public Status getStatus(){
        return status;
    }
    public double monthlyPay(){
        return salary;
    }
    @Override 
    public String role(){
        return "员工";
    }
    @Override
    public String toString(){
        return "id:"+id+"name:"+getName()+"salary:"+salary+"hireday:"+hireDate.toString();
    }
    @Override
    public boolean equals(Object e){
        if(e instanceof Employee){
            return ((Employee)e).getId()==this.getId();
        }
        return false;
    }
    @Override
    public int hashCode(){
        return Integer.hashCode(id);
    }
    protected void log(String msg){

    }
    public final void clockIn(){

    }
    public static class Builder{
        private String name;
        private double salary;
        public Builder(String name){
            this.name=name;
        }
        public Builder salary(double salary){
            this.salary=salary;
            return this;
        }
        public Employee build(){
            return new Employee(name, salary);
        }
    }
}
