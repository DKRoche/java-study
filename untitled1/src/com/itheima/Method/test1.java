package com.itheima.Method;

/*
* 面向对象：以类的方式组织代码，以对象的组织（封装）数据
*/

//内部类
public class test1 {
    public static void main(String[] args) {
        Outer o = new Outer();
        Object i = o.new Inner1();
        Outer.Inner1 oi = new Outer().new Inner1();//创建内部类的对象

        oi.show1();
        Outer.Inner2.show2();//静态方法直接通过类名调用
        o.show3();


        new Animal(){
            @Override
            public void eat() {
                System.out.println("再重写了eat方法");
            }
        }.eat();                //4.匿名内部类： 继承关系，方法重写，创建对象
    }


    public static void method(Animal a){
        a.eat();
    }
}


//一个java类中可以有多个class类，但只能有一个public class
class Outer{
    String name;
    private int a = 10;
    static int b = 100;

    class Inner1 {              //1.内部类
        int a = 20;
        static int b = 100;

        public void show1() {
            int a = 30;
            System.out.println(a);//30
            System.out.println(this.a);//20
            System.out.println(Outer.this.a);//10，能获得外部类的私有变量
            System.out.println();
        }
    }


    static class Inner2{        //2.静态内部类
        public static void show2(){
            Outer o = new Outer();
            System.out.println(o.a);//10    静态内部类访问外部类的变量或方法需要先创建对象
            System.out.println(b);//100                       可以直接访问静态对象或者静态方法
            System.out.println();
        }
    }


    public void show3(){        //3.局部内部类：方法里的类
        int aa = 1000;

        class Inner3{               //
            public void method(){
                System.out.println(aa);//1000
                System.out.println(a);//10  可直接获得外部类的变量或方法
            }
        }

        Inner3 i3 = new Inner3();
        i3.method();
        System.out.println();
    }
}


abstract class Animal{
    public abstract void eat();
}
