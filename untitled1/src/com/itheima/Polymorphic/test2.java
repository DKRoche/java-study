package com.itheima.Polymorphic;

//多态调用成员，父类必须要定义，并输出父类类型的调用成员
public class test2 {
    public static void main(String[] args) {
        Animal a = new Dog();
        System.out.println(a.name);//动物     输出父类成员
        a.show();//Dog --- 方法               show方法被覆盖重写，所以输出子类成员

        //多态弊端，无法调用子类特用功能work()
        if (a instanceof Dog) {     //判断对象a的类型是否属于Dog类
            Dog d = (Dog) a;        //解决方法：强制类型转化
            d.work();
        }
        else if (a instanceof Cat){
            Cat c = (Cat) a;
            c.work();
        }

/*
        //简化版
        if (a instanceof Dog d) {
            d.work();
        }
        else if (a instanceof Cat c){
            c.work();
        }
*/
    }
}

class Animal{
    String name = "动物";
    public void show(){
        System.out.println("Animal --- show方法");
    }
}

class Dog extends Animal{
    String name = "狗";
    public void show(){
        System.out.println("Dog --- show方法");
    }

    public void work(){
        System.out.println("狗在看家");
    }
}

class Cat extends Animal{
    String name = "猫";
    public void show(){
        System.out.println("cat --- show方法");
    }

    public void work(){
        System.out.println("猫在抓老鼠");
    }
}