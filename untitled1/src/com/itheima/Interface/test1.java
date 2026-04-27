package com.itheima.Interface;

//接口不能实例化(但可以接口多态)，其子类抽象方法要重写，可以被类多实现
public class test1 {
    public static void main(String[] args) {
        Frog f = new Frog("小青", 1);
        Animal g = new Frog("小绿", 2);//这样定义只能用animal类的方法

        System.out.println(f.getName() + ", " + f.getAge());
        f.eat();
        f.swim();

        System.out.println(g.getName() + ", " + g.getAge());
        g.eat();
        //g.swim();父类没有这个方法，无法执行
    }
}


//抽象类不能new
abstract class Animal{
    private String name;
    private int age;

    public Animal() {
    }

    public Animal(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    //抽象类的抽象方法只有定义，但在继承的子类中一定要重写并定义
    public abstract void eat();
}


class Rabbit extends Animal{
    public Rabbit() {
    }

    public Rabbit(String name, int age) {
        super(name, age);
    }

    @Override
    public void eat() {
        System.out.println("兔子在吃胡萝卜");
    }
}


class Frog extends Animal implements Swim{
    public Frog() {
    }

    public Frog(String name, int age) {
        super(name, age);
    }

    @Override
    public void swim() {
        System.out.println("青蛙在蛙泳");
    }

    @Override
    public void eat() {
        System.out.println("青蛙在吃虫子");
    }
}


class Dog extends Animal implements Swim{
    public Dog() {
    }

    public Dog(String name, int age) {
        super(name, age);
    }

    @Override
    public void swim() {
        System.out.println("狗在狗刨");
    }

    @Override
    public void eat() {
        System.out.println("狗在吃骨头");
    }
}
