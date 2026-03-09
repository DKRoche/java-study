package com.itheima.z_others;

import java.util.Arrays;
public class ArraysDemo {
    public static void main(String[] args) {
        /*public static String toString(数组)                         将数组拼接成一个字符串
          public static int binarySearch(数组，查找的元素)               二分法查找元素
          public static int[] copyOf(原数组，新数组长度)                 拷贝数组
          public static int[] copyOfRange(原数组，起始索引，结束索引)      拷贝数组（指定范围）
          public static void fill(数组，元素)                           填充数组
          public static void sort(数组)                                按默认方法排序数组
          public static void sort(数组，排序规则)                        按指定规则排序数组
          */

        int[] arr1 = {1, 2, 3, 4, 5, 6, 7, 8, 9};
        String s1 = Arrays.toString(arr1);
        System.out.println(s1);

        int i1 = Arrays.binarySearch(arr1,10);
        System.out.println(i1);//-10    若查找的元素不存在，则返回 -插入点 - 1

        int[] newArr1 = Arrays.copyOf(arr1,10);
        System.out.println(Arrays.toString(newArr1));//小于长度元素截取，大于长度元素取0

        int[] newArr2 = Arrays.copyOfRange(arr1,0,9);//截取索[0, 9)

        Arrays.fill(arr1,100);
        System.out.println(arr1);

        Arrays.sort(arr1);//升序排序
    }
}
