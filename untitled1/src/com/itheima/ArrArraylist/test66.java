package com.itheima.ArrArraylist;

import java.util.ArrayList;

//泛型不具备继承性，但数据具备继承性
public class test66 {
    public static void main(String[] args) {
        ArrayList<Ye> list1 = new ArrayList<>();
        ArrayList<Fu> list2 = new ArrayList<>();
        ArrayList<Zi> list3 = new ArrayList<>();

        method1(list1);
        //method1(list2);报错
        //method1(list3);报错     解决方法：

        method2(list1);//               1.使用泛型方法method（static后面加<E>），接受所有类型
        method2(list2);
        method2(list3);

        method3(list1);//               2.使用通配符? extends 和 ? super，且限定范围为自身及子类 和 父类类型
        method3(list2);
        getaVoid(list3);


        list1.add(new Ye());
        list1.add(new Fu());
        list1.add(new Zi());
    }

    private static void getaVoid(ArrayList<Zi> list3) {
        method3(list3);
    }

    public static void method1(ArrayList<Ye> list){

    }
    public static<E> void method2(ArrayList<E> list){

    }
    public static void method3(ArrayList<? extends Ye> list){

    }
}


class Ye{

}

class Fu extends Ye{

}

class Zi extends Fu{

}