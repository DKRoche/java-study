package com.itheima.FinalAbstractStatic;

//静态变量随着类的加载而加载，优先于对象出现
//静态的方法随着类的加载而创建，非静态的方法随着对象的创建而创建
public class test3 {
    public static void main(String[] args) {
        Frog.bigName = "Animal";//静态变量
        System.out.println(Frog.bigName);
        Frog f = new Frog();
        f.name = "青蛙";
        f.age = 1;
        f.show();
    }
}

class Frog{
    String name;
    int age;
    static String bigName = "ani_";//静态变量

    public Frog() {
    }

    public Frog(String name, int age) {
        this.name = name;
        this.age = age;
    }

    public void show(){
        System.out.println(name + ", " + age + ", " + bigName);
    }
}