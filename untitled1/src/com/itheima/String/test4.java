package com.itheima.String;

//数组改为字符串
import java.util.StringJoiner;
public class test4 {
    public static void main(String[] args) {
        int[] arr = {1, 2, 3};
        StringBuilder sb = new StringBuilder();
        sb.append("[");
        for (int i = 0; i < arr.length; i++) {
            if (i < arr.length - 1) {
                sb.append(arr[i]).append(", ");
            }
            else {
                sb.append(arr[i]).append("]");
            }
        }
        System.out.println(sb);


        //StringJoiner用法
        StringJoiner sj = new StringJoiner(", ", "[", "]");//括号内字符依次是中间， 开始， 结束
        for (int x:arr) {
            sj.add(x + "");
        }
        System.out.println(sj);
    }
}
