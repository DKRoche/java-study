package com.itheima.ArrArraylist;

import java.util.Random;

//打乱数组元素
public class test2 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3, 4, 5};
        for (int i = 0; i < arr.length; i++) {
            Random r = new Random();
            int randomIndex = r.nextInt(arr.length);

            int temp = arr[i];//互换元素, 三个变量
            arr[i] = arr[randomIndex];
            arr[randomIndex] = temp;

//            arr[i] = arr[i] + arr[randomIndex];//互换元素， 两个变量
//            arr[randomIndex] = arr[i] - arr[randomIndex];
//            arr[i] = arr[i] - arr[randomIndex];
        }

        for (int i = 0; i < arr.length; i++) {
            System.out.println(arr[i]);
        }
    }
}
