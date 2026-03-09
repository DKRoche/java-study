package com.itheima.algorithm.sort;

//快速排序
//             把0索引元素作为基准数，其他元素从左找大于的及从右找小于的 再进行交换，最后基准数归位
public class test4 {
    public static void main(String[] args) {
        int[] arr = {6, 1, 2, 7, 9, 3, 4, 5, 10, 8};
        quickSort(arr, 0, arr.length - 1);
        printArr(arr);
    }


    public static void quickSort(int[] arr, int i, int j){
        int start = i;
        int end = j;
        if (start > end){
            return;//递归出口
        }

        //记录基准值
        int baseNumber = arr[i];
        while (start != end){
            //利用end，从后往前找比基准数小的数字   必须end写在start前面，保证停止时不会越位
            while (true){
                if (end <= start || arr[end] < baseNumber){
                    break;
                }
                end--;
            }

            //利用start，从前往后找比基准数大的数字
            while (true){
                if (end <= start || arr[start] > baseNumber){
                    break;
                }
                start++;
            }

            //把end和start指向的元素交换
            int temp = arr[start];
            arr[start] = arr[end];
            arr[end] = temp;
        }

        //end和start指向同一位置，基准数归位
        int temp = arr[i];
        arr[i] = arr[start];
        arr[start] = temp;


        //确定6左边和右边的范围，并递归
        quickSort(arr, i, start - 1);
        quickSort(arr, end + 1, j);
    }


    private static void printArr(int[] arr){
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}
