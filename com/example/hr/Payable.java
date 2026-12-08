package com.example.hr;

public interface Payable {
    double monthlyPay();
    default String payInfo(){
        return "月薪 "+monthlyPay();
    }
}
