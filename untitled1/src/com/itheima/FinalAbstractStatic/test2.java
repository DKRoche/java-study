package com.itheima.FinalAbstractStatic;

//抽象类不能实例化，其子类的抽象方法要重写
public class test2 {
    public static void main(String[] args) {
        Adult a = new Adult("张三", 20);
        a.work();
    }
}


abstract class Person {
    private String name;
    private int age;

    public Person() {
    }

    public Person(String name, int age) {  //可以有构造方法
        this.name = name;
        this.age = age;
    }

    public abstract void work();    //抽象方法
}


class Adult extends Person {

    public Adult() {
    }

    public Adult(String name, int age) {
        super(name, age);
    }

    @Override
    public void work() {
        System.out.println("996社牲");
    }
}
