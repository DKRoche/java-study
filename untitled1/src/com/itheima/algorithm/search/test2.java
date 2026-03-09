package com.itheima.algorithm.search;

import java.util.ArrayList;

//二分查找  数组必须是有序的
public class test2 {
    public static void main(String[] args) {
        int[] arr = {1, 5, 8, 11, 32, 38, 48, 60};
        int number = 8;
        int i = binarySearch(arr, number);
        System.out.println(i);//2
    }

    public static int binarySearch(int[] arr, int number){
        int min = 0;
        int max = arr.length - 1;
        while (true){
            if (min > max){
                return -1;
            }

            //进行number与arr[mid]的判断
            int mid = (min + max) / 2;
            if (arr[mid] > number){
                max = mid - 1;
            }
            else if (arr[mid] <number){
                min = mid + 1;
            }
            else{
                return mid;//最终mid为要找的索引值
            }
        }
    }
}
