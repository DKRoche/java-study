package com.itheima.ArrArraylist;

import java.util.Arrays;

//泛型类的使用
//泛型的好处：统一数据类型；在编译阶段确定数据类型
public class test5 {
    public static void main(String[] args) {
        myArrayList<String> list = new myArrayList<>();
        list.add("111");
        list.add("222");

        System.out.println(list.get(0));//111
        System.out.println(list);
        System.out.println(list.toString());

    }
}


//定义一个泛型类
class myArrayList<E> {
    Object[] obj = new Object[10];
    int size;

    //定义一个泛型方法
    public <E>boolean add(E e){
        obj[size] = e;
        size++;
        return true;
    }

    public E get(int index){
        return (E) obj[index];//强转为E类型
    }

    public String toString(){
        return Arrays.toString(obj);
    }
}