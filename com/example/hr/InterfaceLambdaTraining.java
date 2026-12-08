package com.example.hr;

import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;
public class InterfaceLambdaTraining {
    public static class Ra1 implements Runnable{
        @Override //仅供案例一使用
        public void run(){
            System.out.println("普通方式");
        }
    }

    public static class Cs1 implements Consumer<String> {
        @Override //仅供案例二使用
        public void accept(String text) {
            System.out.println(text);
        }
    }

    public static class Sp1 implements Supplier<String>{
        @Override //仅供案例三使用
        public String get(){
            return "你好Supplier";
        }
    }
    public static String createMessage() {
        return "方法引用";//仅供案例三使用
    }

    public static class Fc1 implements Function<String,Integer>{
        @Override //仅供案例四使用
        public Integer apply(String str){
            return str.length();
        }
    }

    public static class Pd1 implements Predicate<String>{
        @Override //仅供案例五
        public boolean test(String text){
            return text.length()>3;
        }
    }

    public static void main(String[] args) {
        //案例一
        Runnable ra1=new Ra1(); 
        ra1.run();

        Runnable ra2=new Runnable() {
            @Override
            public void run(){
                System.out.println("匿名内部类");
            }
        };
        ra2.run();

        Runnable ra3=()->System.out.println("Lambda");
        ra3.run();
        

        //案例二
        Consumer<String> cs1=new Cs1();
        cs1.accept("普通方式");

        Consumer<String> cs2=new Consumer<String>() {
            @Override 
            public void accept(String text){
                System.out.println(text);
            }
        };
        cs2.accept("匿名内部类");

        Consumer<String> cs3=(a)->System.out.println(a);
        cs3.accept("Lambda");

        Consumer<String> cs4=System.out::println;
        cs4.accept("方法调用");


        //案例三
        Supplier<String> sp1=new Sp1();
        System.out.println(sp1.get());

        Supplier<String> sp2=new Supplier<String>() {
            @Override 
            public String get(){
                return "匿名内部类";
            }
        };
        System.out.println(sp2.get());
        
        Supplier<String> sp3=()->"Lambda";
        //默认返回，也可以块包裹起来
        // Supplier<String> sp3=()->{
        //     return "Lambda";
        // };
        System.out.println(sp3.get());
        
        Supplier<String> sp4=InterfaceLambdaTraining::createMessage;
        System.out.println(sp4.get());


        //案例四
        Function<String,Integer> fc1=new Fc1();
        System.out.println(fc1.apply("hello"));
        
        Function<String,Integer> fc2=new Function<String,Integer>() {
            @Override
            public Integer apply(String str){
                return str.length();
            }
        };
        System.out.println(fc2.apply("hello!"));

        Function<String,Integer> fc3=(a)->a.length();
        System.out.println(fc3.apply("hello!!"));

        Function<String,Integer> fc4=String::length;
        System.out.println(fc4.apply("hello!!!"));
        

        //案例五
        Predicate<String> pd1=new Pd1();
        System.out.println(pd1.test("hello"));

        Predicate<String> pd2=new Predicate<String>(){
            @Override 
            public boolean test(String text){
                return text.length()>3;
            }
        };

        Predicate<String> pd3=(x)->x.length()>3;

        Predicate<String> pd4=pd1::test;
        //方法引用有4种 对象::实例方法、类名::静态方法、类名::实例方法、类名::new
        //类名::实例方法比较特殊，第一个传入的参数，会自动作为调用这个实例方法的对象（比如String::length()）
    }
    
}
