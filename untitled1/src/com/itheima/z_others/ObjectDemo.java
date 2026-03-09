package com.itheima.z_others;

public class ObjectDemo {
    public static void main(String[] args) {
/*
        public String       toString()          返回对象的字符串形式
        public boolean      equals(Object obj)  比较两个对象是否相等
        public Object       clone(int a)        对象克隆    1.浅克隆:引用数据类型只拷贝其地址值  (默认)
                                                           2.深克隆：串池复用，数据类型全部重新建立

        public static boolean equals(Object a, Object b)        先做非空判断，再比较两个对象
*/

        Object obj = new Object();
        String str1 = obj.toString();
        System.out.println(str1);//对象str1的地址值转化的字符串 java.lang.Object@2d98a335

        String s = "abc";
        String x = "abc";
        StringBuilder sb = new StringBuilder("abc");
        System.out.println(s.equals(x));//true，同一个地址值
        System.out.println(s.equals(sb));//false, 查看String源码为先进行判断是否为字符串，再比较属性值，sb是创建的对象不是字符串直接false
        System.out.println(sb.equals(s));//false，查看StringBuilder源码返回地址值，两个对象地址值不同false



    }
}
