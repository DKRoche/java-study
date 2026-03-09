package com.itheima.Exception;

public class test2 {
    public static void main(String[] args) {

        try {
            test(11);
        } catch (myException e) {
            //增加一些处理异常的代码
            System.out.println("myException->" + e);
        }
    }

    //可能存在异常的方法
    static void test(int a) throws myException{
        System.out.println("传递的参数为： " + "a");
        if (a > 10)
            throw new myException(a);

        System.out.println("OK");
    }
}
