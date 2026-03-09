package com.itheima.Polymorphic;

public class test3 {
    public static void main(String[] args) {
        Person_2 p1 = new Person_2();
        Person_2 p2 = new Person_2();
        Animal_2 a1 = new Dog_2(2,"黑色");
        Animal_2 a2 = new Cat_2(3, "白色");

        p1.keepPet(a1);
        p2.keepPet(a2);
    }
}


class Animal_2{
    private int age;
    private String color;

    public Animal_2() {
    }

    public Animal_2(int age, String color) {
        this.age = age;
        this.color = color;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public void eat(String food){
        System.out.println("在吃" + food);
    }
}

class Dog_2 extends Animal_2{
    public Dog_2() {
    }

    public Dog_2(int age, String color) {
        super(age, color);
    }

    @Override
    public void eat(String food){
        System.out.println(getAge() + "岁的" + getColor() + "狗在吃" + food);
    }
}

class Cat_2 extends Animal_2{
    public Cat_2() {
    }

    public Cat_2(int age, String color) {
        super(age, color);
    }

    @Override
    public void eat(String food){
        System.out.println(getAge() + "岁的" + getColor() + "猫在吃" + food);
    }

}

class Person_2{
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public void keepPet(Animal_2 a){
        if (a instanceof Dog_2 d){
            String food = "骨头";
            System.out.println("年龄为" + getAge() + "岁的老王在喂一只");
            d.eat(food);
        }
        else if (a instanceof Cat_2 c){
            String food = "鱼干";
            System.out.println("年龄为" + getAge() + "岁的老李在喂一只");
            c.eat(food);
        }
    }
}
