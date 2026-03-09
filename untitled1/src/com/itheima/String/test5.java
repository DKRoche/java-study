package com.itheima.String;

import java.util.Scanner;

//输出一个九九乘法表
public class test5 {
    public static void main(String[] args) {
        for (int i = 1; i < 9; i++){
            for (int j = 1; j <= i; j++){
                System.out.print(i+"*"+j+"="+ i*j + "\t");
            }
            System.out.println();//换行
        }



        //输出一个金字塔
        for (int i = 0; i < 5; i++) {
            for (int j = 5; j > i; j--) {
                System.out.printf(" ");
            }
            for (int j = 0; j <= i; j++) {
                System.out.printf("*");
            }
            for (int j = 0; j < i; j++) {
                System.out.printf("*");
            }

            System.out.println();
        }
    }
}
