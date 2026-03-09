package com.itheima.algorithm.sort;

//选择排序
//              从0索引元素开始，比较后面每一个元素，小的放前面大的放后面，以此类推
public class test2 {
    public static void main(String[] args) {
        int[] arr = {2, 1, 4, 3};

        for (int i = 0; i < arr.length - 1; i++) {
            for (int j = i +1 ; j < arr.length; j++) {
                if (arr[i] > arr[j]){
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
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
