package com.itheima.z_others;

//Lambda表达式  简化匿名内部类的书写
//              只能简化函数式接口的匿名内部类（只有一个抽象方法的接口）
public class LambdaDemo {
    public static void main(String[] args) {
        method(new Swim() {
            @Override
            public void swimming() {
                System.out.println("正在游泳。。。");
            }
        });


        //简化改写
        method(
                () -> {
                    System.out.println("正在游泳。。。");
                }
        );
    }


    public static void method(Swim s){
        s.swimming();
    }
}


interface Swim{
    public abstract void swimming();
}