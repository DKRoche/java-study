package com.itheima.ArrArraylist;

import java.util.Arrays;

public class test1 {
    public static void main(String[] args) {
        String[] arr1 = new String[]{"aaa", "bbb", "ccc"};//静态初始化值
        String[] arr2 = new String[3];//动态初始化, 3个元素，默认初始化值0
        System.arraycopy(arr1,0,arr2,0,3);//数组拷贝

        //遍历数组
        int[] arr3 = {1, 2, 3, 4, 5};
        for (int i = 0; i < arr3.length; i++) {
            System.out.println(arr3[i]);
        }
        System.out.println(Arrays.toString(arr3));

        System.out.println(printArr(arr1));

    }


    //方法：打印数组
    private static String printArr(String[] arr){
        if (arr == null)
            return "NULL";
        else if (arr.length == 0)
            return "[]";

        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < arr.length; i++) {
            if (i == arr.length - 1){
                sb.append(arr[i]);
                break;
            }

            sb.append(arr[i] + ", ");
        }
        sb.append("]");

        return sb.toString();
    }
}
