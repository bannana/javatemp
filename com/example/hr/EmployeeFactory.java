package com.example.hr;

public interface EmployeeFactory {
    Employee create(String name, double salary);
}
