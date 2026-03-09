package com.itheima.Exception;

/*
    三种Java异常处理： try、catch、finally、throw、throws

    1. 检查性异常：最具代表的检查性异常是用户错误或问题引起的异常，这是程序员无法预见的。
    例如，要打开一个不存在文件时，一个异常就发生了，这些异常在编译时不能被简单地忽略。

    2. 运行时异常：一般由程序的逻辑错误引起
    例如，数组下标异常，空指针异常，程序可以选择捕获处理，也可以不处理

    3. 错误ERROR：由java虚拟机生成并抛出，大多数错误与程序员的操作无关
    例如，当栈溢出时，一个错误就发生了，它们在编译也检查不到的；内存不足抛出OutOfMemoryError，终止进程
*/

public class test1 {
    public static void main(String[] args) {
        int a = 1;
        int b = 0;

        try {
            new test1().divide1(1,0);
        }catch (ArithmeticException e) {
            System.out.println("程序出现异常，变量b不能为0");
        }finally {
            System.out.println("<UNK>");
        }

        new test1().divide2(1,0);
    }

    //声明异常类型，不影响正常执行流
    public double divide1(int a, int b) throws ArithmeticException {
        return a/b;
    }

    //主动抛出异常，抛出后中止程序
    public double divide2(int a, int b) {
        if (b == 0)
            throw new ArithmeticException("除数不能为0");

        return a/b;
    }
}
