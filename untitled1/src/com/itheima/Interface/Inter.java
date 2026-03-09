package com.itheima.Interface;

public interface Inter {
    public abstract void show1();


/*
    接口中默认方法:
        1.默认方法不是抽象方法，不强制重写，若是被重写，需去掉关键字default
        2.public可以省略，default不可省略
        3.多个接口中不能存在相同名字的方法
*/
    public default void show2() {
        System.out.println("接口中的默认方法-----show2");
    }


/*  接口中的静态方法：
        1.静态方法只能通过接口名调用，不能通过实现类或者对象名调用
        2.public可以省略，default不可省略
*/
    public static void show3(){
        System.out.println("接口中的静态方法-----show3");
    }
}
