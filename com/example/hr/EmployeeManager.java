package com.example.hr;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class EmployeeManager {
    private List<Employee> arr=new ArrayList<Employee>();
    class Reporter{
        void printAll(){
            for(var it:arr){
                System.out.println(it.getName()+" "+it.role()+" "+it.getStatus()+" "+it.getSalary());
            }
        }
        EmployeeManager owner(){
            return EmployeeManager.this;
        }
    }
    public void addEmployee(Employee e){
        arr.add(e);
    }
    public int size(){
        return arr.size();
    }
    public Employee ts(int id){
        return arr.get(id);
    }
    public Employee find(String name){
        for(Employee i:arr){
            if(name.equals(i.getName()))return i;
        }
        return null;
    }
    public boolean rs(String name,double pr){
        Employee person=find(name);
        if(person!=null){
            person.raiseSalary(pr);
            return true;
        }else return false;
    }
    public int giveBonus(double amount,String... names){
        int succ=0;
        for(var it:names){
            Employee tar=find(it);
            if(tar instanceof Manager ta){
                ta.bonus=amount;
                succ++;
            }
        }
        return succ;
    }
    public void sortedBySalaryAnonymous(){
        arr.sort(new Comparator<Employee>() {
            @Override 
            public int compare(Employee a,Employee b){
                return Double.compare(a.getSalary(),b.getSalary());
            }
        });
    }

    public void sortedBySalaryLambda(){
        arr.sort((a,b)->Double.compare(a.getSalary(),b.getSalary()));
    }

    public void sortedBySalaryMethodReference(){
        arr.sort(Comparator.comparing(Employee::getSalary));
    }

    public void sortedByName(){
        arr.sort(Comparator.comparing(Employee::getName));
    }
    public void sortedByHireTime(){
        arr.sort((a,b)->a.getDate().compareTo(b.getDate()));
    }
    public void sortedByNameThenSalary() {
        arr.sort(
            Comparator.comparing(Employee::getName)
                .thenComparing(
                    Comparator.comparing(Employee::getSalary).reversed()
                )
        );
    }
}
