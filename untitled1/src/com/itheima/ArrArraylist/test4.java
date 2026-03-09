package com.itheima.ArrArraylist;

//ArrayList集合用法
import java.util.ArrayList;
public class test4 {
    public static void main(String[] args) {
        ArrayList<String> list = new ArrayList<>();
        Boolean reasult1 = list.add("aaa");//添加成功, 并返回true给布尔值
        list.add("bbb");
        list.add("ccc");

        Boolean reasult2 = list.remove("aaa");//删除成功, 并返回true给布尔值
        System.out.println("result2为 " + reasult2);//ture
        System.out.println(list);//打印剩余的集合[bbb,ccc]

        String reasult3 = list.remove(0);//删除此时的0索引bbb
        System.out.println("result3为 " + reasult3);//打印被删除的元素bbb
        System.out.println(list);//打印剩余的集合[ccc]

        String reasult4 = list.set(0, "aaa");//修改0索引为aaa，并返回被修改的值
        System.out.println("result4为 " + reasult4);//打印被修改的元素ccc
        System.out.println(list);//打印此时的集合[aaa]

        System.out.println(list.get(0));//aaa

        System.out.println(list.size());//1
    }
}
