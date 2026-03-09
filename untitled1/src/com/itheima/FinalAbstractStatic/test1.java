package com.itheima.FinalAbstractStatic;

//final修饰则表明该或变量不能改变，或方法不能重写，或类不能被继承
public class test1 {
    public static void main(String[] args) {
        final int a = 1;         //final修饰基本数据类型时，记录的值不能改变
        System.out.println(a);

        Student S = new Student("张三", 20);
/*
        S = new Student();       //final修饰引用数据类型时，记录的地址值不能改变，
*/
        S.setName("李四");        //                                      但内部的值可以改变
        S.setAge(30);            //
        System.out.println(S);

        final int[] ARR =  {1, 2, 3, 4, 5};
        ARR[0] = 10;             //

        String A = "不可变";           //字符串是不可变的, 其同时被private 和final 修饰
    }
}


class Fu{
    public final void show(){
        System.out.println();
    }
}

class Zi extends Fu{
/*
    @Override
    public final void show(){     //报错
        System.out.println();
    }
*/
}


class Student{
    private String name;
    private int age;

    public Student(String name) {
        this.name = name;
    }

    public Student(String name, int age) {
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
}