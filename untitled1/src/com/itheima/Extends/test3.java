package com.itheima.Extends;

//构造器继承
public class test3 {
    public static void main(String[] args) {
        Adult p = new Adult();
        Adult pp = new Adult("李四", 25);

        System.out.println(p.name + ", " + p.age);
        System.out.println(pp.name + ", " + pp.age);
    }
}

class Person{
    String name;                    //
    int age;                        //
    {
        System.out.printf("静态代码块执行了"); //静态代码块：随着类的加载而加载，只执行一次
    }

    {
        System.out.println("开始创建对象了");  //构造方法块：一.写在成员位置，创建对象时会先执行构造方法块，不灵活
    }

    public Person(){
        this("张三",20);  //更改String, age默认值，只能写在第一行
        System.out.println("父类的无参构造");

        //this(null.0);                       //          二.或者通过this 33      三.或另写一个方法调用
    }

    public Person(String name , int age){
        System.out.println("开始创建对象了");//
        this.name = name;
        this.age = age;
    }
}

class Adult extends Person{
    public Adult(){
        //子类构造方法中第一行默认隐藏的super() 会去访问父类的无参构造
        super();
        System.out.println("子类的无参构造");
        }

    public Adult(String name, int age){
        super(name, age);//手写，传递给父类赋值
    }
}