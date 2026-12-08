package com.example.hr;

import java.util.List;

public class Payroll{
    public static double total(List<Payable> list){
        double acc=0;
        for(Payable it:list){
            acc+=it.monthlyPay();
        }
        return acc;
    }
}
