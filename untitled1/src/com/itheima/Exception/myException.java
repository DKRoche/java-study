package com.itheima.Exception;

//自定义的异常类，大于10抛出
public class myException extends Exception {
    private int detail;

    public myException(int a) {
        this.detail = a;
    }

    @Override
    public String toString() {
        return "myException{" + "detail=" + detail + '}';
    }
}
