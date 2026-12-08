package com.example.hr;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.*;

public class ExceptionsDemo {
    List<Employee> le=new ArrayList<>();
    int[] num=new int[5];
    public static void main(String[] args){
        ExceptionsDemo ed=new ExceptionsDemo();
        ed.test();
        try{
            ed.add(new Employee("aa", 100));
            ed.add(new Employee("aa", 100));
        }catch(DuplicateEmployeeException e){
            System.out.println(e.getMessage());
        }
        
        try{
            ed.find("bb");
        }catch(EmployeeNotFoundException e){
            System.out.println(e.getMessage());
        }
        
    }
    void test(){
        try{
            int[] num=new int[5];
            num[5]=10;
        }catch(ArrayIndexOutOfBoundsException e){
            System.out.println("数组越界"+
                e.getMessage()+
                e.getClass().getSimpleName()
            );
        }

        try{
            String str=null;
            str.length();
        }catch(NullPointerException e){
            System.out.println("空指针"
                +e.getMessage()
                +e.getClass().getSimpleName()
            );
        }

        try{
            String str="abc";
            int n=Integer.parseInt(str);
        }catch(NumberFormatException e){
            System.out.println("数字格式有误"
                +e.getMessage()
                +e.getClass().getSimpleName()
            );
        }
        try{
            readFirstLine("/Users/wjh/Desktop/test.txt");
        }catch(IOException e){
            System.out.println("IO错误"
                +e.getMessage()
                +e.getClass().getSimpleName()
            );
        }
    }
    static String readFirstLine(String path)throws IOException{
        return Files.readAllLines(Path.of(path)).get(0);
    }
    static class EmployeeNotFoundException extends Exception{
        public EmployeeNotFoundException(String message){
            super(message);
        }
        public EmployeeNotFoundException(String message,Throwable cause){
            super(message,cause);
        }
    }
    static class DuplicateEmployeeException extends RuntimeException{
        public DuplicateEmployeeException(String message){
            super(message);
        }
        public DuplicateEmployeeException(String message,Throwable cause){
            super(message,cause);
        }
    }
    void add(Employee e) throws DuplicateEmployeeException{
        for(Employee it:le){
            if(it.getName().equals(e.getName())){
                throw new DuplicateEmployeeException("已重复");
            }
        }
        le.add(e);
    }
    Employee find(String name)throws EmployeeNotFoundException{
        for(Employee it:le){
            if(it.getName().equals(name)){
                return it;
            }
        }
        throw new EmployeeNotFoundException("未找到");
    }
    
}