package com.itheima.Interface;

public class InterImp implements Inter {
    public static void main(String[] args) {
        InterImp i = new InterImp();
        i.show1();
        i.show2();//可直接调用Inter接口中的show2()方法，也可进行重写
        Inter.show3();//只能通过接口名调用
    }

    @Override
    public void show1() {
        System.out.println("重写接口方法-----show1");
    }

/*
    @Override
    public void show2() {
        System.out.println("重写接口方法-----show2. ");
    }
*/
}
