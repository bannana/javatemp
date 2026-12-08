package com.example.hr;
import java.util.ArrayList;

import com.example.hr.EmployeeManager.Reporter;
public class EmployeeTest {
    public static void repeat(int time,Runnable task){
        for(int i=0;i<time;i++){
            task.run();
        }
    }
    public static void main(String[] args){
        EmployeeManager em=new EmployeeManager();
        em.addEmployee(new Manager("tom", 100));
        em.addEmployee(new Manager("jerry", 100));
        System.out.println(em.find("tom").getSalary());
        System.out.println(em.giveBonus(50, "tom","jerry"));
        em.find("tom").log("c");
        System.out.println(em.find("tom").getSalary());
        EmployeeFactory factory = Employee::new;
        Employee employee = factory.create("test", 5000);
        System.out.println(employee);
        repeat(3, () -> System.out.println("hi"));
        int[] count={0};
        repeat(3, () -> count[0]++);
        EmployeeManager.Reporter reporter=em.new Reporter();
        reporter.printAll();
        Employee built = new Employee.Builder("builder员工")
            .salary(5000)
            .build();

        System.out.println(built.getName());
        System.out.println(built.getSalary());
    }
}
