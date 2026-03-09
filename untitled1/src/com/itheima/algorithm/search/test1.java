package com.itheima.algorithm.search;

import java.util.ArrayList;

//基本查找
public class test1 {
    public static void main(String[] args) {
        int[] arr = {132, 216, 651, 2123, 15};
        int number = 15;
        ArrayList i = basicSearch(arr, number);
        System.out.println(i);//4
    }


    public static ArrayList<Integer> basicSearch(int[] arr, int number){
        ArrayList<Integer> list = new ArrayList<>();
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == number){
                list.add(i);
            }
        }
        return list;//返回原集合的索引
    }
}

