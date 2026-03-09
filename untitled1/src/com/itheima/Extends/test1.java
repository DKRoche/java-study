package com.itheima.Extends;

public class test1 {
    public static void main(String[] args) {
        Zi son = new Zi();

        son.ziShow();
        son.eat();//继承父类Fu的eat方法
        son.drink();
    }
}

class Fu{
    String name = "fu";
    public void eat(){
        System.out.println("吃饭");
    }
}

class Zi extends Fu{
    String name = "zi";
    public void ziShow(){
        String name = "ziShow";

        System.out.println(name);//ziShow   就近原则
        System.out.println(this.name);//zi  成员变量
        System.out.println(super.name);//fu 父类成员变量
    }

    public void drink(){
        System.out.println("喝可乐");
    }
}
