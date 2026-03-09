package com.itheima.Method;

//类里属性私有，get/set
//定义数组存储三个商品对象，打印三个属性name,price,number，更改number值，打印单价平均值
import java.util.Scanner;
public class test2 {
    public static void main(String[] args) {
        Shop[] arr = new Shop[3];
        Shop p1 = new Shop("薯片", 5, 100);
        Shop p2 = new Shop("香肠", 10, 100);
        Shop p3 = new Shop("AD钙奶", 12, 100);
        arr[0] = p1;
        arr[1] = p2;
        arr[2] = p3;

        int totalPrice = 0;
        for (int i = 0; i < arr.length; i++) {
            Scanner sc = new Scanner(System.in);
            System.out.println("更改库存 ");
            int number = sc.nextInt();//输入1000，
            arr[i].setNumber(number); //          更改number为1000

            totalPrice = totalPrice + arr[i].getPrice();//三件商品单价和

            Shop shop = arr[i];
            System.out.println(shop.getName() +" "+ shop.getPrice() +" "+ shop.getNumber());
        }

        double aveargePrice = totalPrice * 1.0 / arr.length;//商品单价平均值
        System.out.println("剩余商品的平均价格为：" + aveargePrice);

/*
        //nextInt();接受整数，遇到空格停止，内存中若有剩余则被下一次键盘输入自动接收
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入第一个整数：");//123 123
        int num1 = sc.nextInt();
        System.out.println(num1);//123
        System.out.println("请输入第二个整数：");
        int num2 = sc.nextInt();//跳过
        System.out.println(num2);//123

        //nextLine();接受一整行键盘输入, 二者不混用
*/
    }
}

class Shop{
    private String name;
    private int price;
    private int number;

    public Shop(){

    }

    public Shop(String name, int price, int number){
        this.name = name;
        this.price = price;
        this.number = number;
    }

    public void setName(String name){
        this.name = name;
    }
    public String getName(){
        return name;
    }

    public void setPrice(int price){
        this.price = price;
    }
    public int getPrice(){
        return price;
    }

    public void setNumber(int number){
        this.number = number;
    }
    public int getNumber(){
        return number;
    }
}
