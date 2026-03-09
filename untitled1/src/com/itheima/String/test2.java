package com.itheima.String;

//遍历字符串, 并找出重复字符数
import java.util.Scanner;
public class test2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str1 = sc.next();
        int bigCount = 0;
        int smallCount = 0;
        int numberCount = 0;

        for (int i = 0; i < str1.length(); i++) {
            char c = str1.charAt(i);//遍历字符串
            System.out.printf(c + " ");
            if (c>='A' && c<='Z')
                bigCount++;
            else if  (c >= 'a' && c <= 'z')
                smallCount++;
            else if (c >= '0' && c<= '9')
                numberCount++;
        }
        System.out.println();
        System.out.println(bigCount);
        System.out.println(smallCount);
        System.out.println(numberCount);

        sc.close();
    }
}
