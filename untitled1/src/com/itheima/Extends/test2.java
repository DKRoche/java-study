package com.itheima.Extends;

//方法重写，
// 1.只有虚方法表中的方法才能被重写  2.子类访问权限必须大于父类 public > protect > default > private  3.子类方法返回值类型必须小于父类
public class test2 {
    public static void main(String[] args) {
        OverseaStudent stu = new OverseaStudent();

        stu.eat();
        stu.drink();
        stu.lunch();
    }
}

class Student{
    public void eat(){
        System.out.println("吃米饭");
    }

    public void drink(){
        System.out.println("喝茶");
    }
}

class OverseaStudent extends Student{

    //子类方法重写
    @Override
    public void eat(){
        System.out.println("吃汉堡包");
    }
    @Override
    public void drink(){
        System.out.println("喝咖啡");
    }

    public void lunch(){
        super.eat();//吃米饭
        super.drink();//喝茶
        this.eat();//吃汉堡包
        this.drink();//喝咖啡
    }
}