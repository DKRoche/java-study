package com.itheima.Polymorphic;

//多态
//   1.有继承关系  2.有父类指向子类  3.有方法的重写
public class test1 {
    public static void main(String[] args) {
        Student s = new Student();
        s.setName("张三");
        s.setAge(18);

        Teacher t = new Teacher();
        t.setName("李老师");
        t.setAge(30);

        Adminstrater a = new Adminstrater();
        a.setName("王老师");
        a.setAge(45);

        register(s);                            //
        register(t);                            //
        register(a);                            //
    }

    public static void register(Person p){      //Person类型用于接受三种子类对象
        p.show();
    }
}


class Person{
    private String name;
    private int age;

    public Person(){
    }

    public Person(String name, int age){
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

    public void show(){
        System.out.println(name + ", " + age);
    }
}


class Student extends Person{

    @Override
    public void show(){
        System.out.println("学生的信息为：" + getName() + ", " + getAge());
    }
}


class Teacher extends Person{

    @Override
    public void show(){
        System.out.println("老师的信息为：" + getName() +", " + getAge());
    }
}


class Adminstrater extends Person{

    @Override
    public void show(){
        System.out.println("管理员的信息为：" + getName() + ", " + getAge());
    }
}