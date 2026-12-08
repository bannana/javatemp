package com.example.hr;
import java.lang.reflect.Array;
import java.time.LocalDate;
import java.util.*;

public class Main {
    public static void main(String[] args){
        ArrayList<Employee> arr=new ArrayList<Employee>();
        List<Contractor> con=new ArrayList<>();
        EmployeeManager em=new EmployeeManager();
        Scanner in=new Scanner(System.in);
        outer:
        while(true){
            System.out.println("1.添加员工\n" + //
                                "2.添加经理\n"+
                                "3.添加外包\n"+
                                "4.列出全部员工\n" + //
                                "5.加薪\n" + //
                                "6.发奖金\n" + //
                                "7.按姓名查找\n"+
                                "8.排序显示\n"+
                                "9.计算总支出\n"+
                                "0.退出\n");
            int ins=in.nextInt();
            String name;
            double salary;
            int year;
            int month;
            int day;
            int tim;
            double pr;
            Employee nw;
            double bonus;
            int num;
            Contractor ct;
            switch (ins) {
                case 0:
                    break outer;
                case 1:
                    System.out.println("姓名：");
                    name=in.next();
                    System.out.println("工资：");
                    salary=in.nextDouble();
                    System.out.print("请输入年：");
                    year = in.nextInt();
                    System.out.print("请输入月：");
                    month = in.nextInt();
                    System.out.print("请输入日：");
                    day = in.nextInt();
                    nw=new Employee(name,salary,LocalDate.of(year, month, day));
                    em.addEmployee(nw);
                    break;
                case 2:
                    System.out.println("姓名：");
                    name=in.next();
                    System.out.println("工资：");
                    salary=in.nextDouble();
                    nw=new Manager(name,salary);
                    em.addEmployee(nw);
                    break;
                case 3:
                    System.out.println("姓名：");
                    name=in.next();
                    System.out.println("时薪：");
                    salary=in.nextDouble();
                    System.out.println("时长：");
                    tim=in.nextInt();
                    ct=new Contractor(name,salary,tim);
                    con.add(ct);
                    break;
                case 4:
                    EmployeeManager.Reporter rp=em.new Reporter();
                    rp.printAll();
                    for(var it:con){
                        System.out.println(it.getName()+" "+it.monthlyPay());
                    }
                    break;
                case 5:
                    System.out.println("请输入加薪姓名：");
                    name=in.next();
                    System.out.println("请输入加薪幅度：");
                    pr=in.nextDouble();
                    em.rs(name,pr);
                    break;
                case 6:
                    System.out.println("请输入奖金人数：");
                    num=in.nextInt();
                    System.out.println("输入奖金额度：");
                    bonus=in.nextDouble();
                    String[] jiang=new String[num];
                    for(int i=0;i<num;i++){
                        System.out.println("请输入第"+(i+1)+"同事姓名：");
                        name=in.next();
                        jiang[i]=name;
                    }
                    System.out.println("成功人数："+em.giveBonus(bonus, jiang));
                    break;
                case 7:
                    System.out.println("请输入查找姓名：");
                    name=in.next();
                    Employee ee=em.find(name);
                    boolean flag=true;
                    if(ee!=null)System.out.println("已找到："+ee.getName()+"状态："+ee.getStatus());
                    for(Contractor who:con){
                        if(who.getName().equals(name)){
                            System.out.println("已找到外包人员："+who.getName()+"状态：不适用");
                            flag=false;
                            break;
                        }
                    }
                    if(flag&&(ee==null))System.out.println("未找到");
                    break;
                case 8:
                    System.out.println("按照什么排序\n1.姓名\n2.工资\n3.入职日期\n");
                    num=in.nextInt();
                    if(num==1)em.sortedByName();
                    else if(num==2)em.sortedBySalaryLambda();
                    else em.sortedByHireTime();
                    EmployeeManager.Reporter rp2=em.new Reporter();
                    rp2.printAll();
                    break;
                case 9:
                    List<Payable> list=new ArrayList<Payable>();
                    for(int i=0;i<em.size();i++){
                        list.add(em.ts(i));
                    }
                    for(int i=0;i<con.size();i++){
                        list.add(con.get(i));
                    }
                    System.out.println("总支出："+Payroll.total(list));
                    break;
                default:
                    System.out.println("输入无效");
                    break outer;
            }
        }
    }
}
