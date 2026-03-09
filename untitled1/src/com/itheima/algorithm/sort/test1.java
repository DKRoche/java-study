package com.itheima.algorithm.sort;

//冒泡排序
//              数据两两比较,小的放前面，大的放后面，比较n-1次
public class test1 {
    public static void main(String[] args) {
        int[] arr = {2, 4, 3, 1};

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = 0; j < arr.length - 1 - i; j++) {
                if (arr[j] > arr[j+1]){
                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }

        printArr(arr);
    }


    private static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
