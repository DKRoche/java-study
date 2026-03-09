package com.itheima.algorithm.sort;

//查入排序  分成有序一组和无序一组
public class test3 {
    public static void main(String[] args) {
        int[] arr = {1, 3, 2, 5, 9, 6};

        //获取无序一组的开始索引
        int startIndex = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] > arr[i+1]){
                startIndex = i + 1;//索引3
                break;
            }
        }

        //将得到无序一组的开始索引 与前面的有序一组的元素进行判断并交换
        for (int i = startIndex; i < arr.length; i++) {
            int j = i;
            while (j > 0 && arr[j] < arr[j-1]){
                int temp = arr[j];
                arr[j] = arr[j-1];
                arr[j-1] = temp;
                j--;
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
