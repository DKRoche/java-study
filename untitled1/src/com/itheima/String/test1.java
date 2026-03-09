package com.itheima.String;

import java.util.Scanner;
import java.util.StringJoiner;
import java.util.regex.*;

//创建字符串对象的三种方法
public class test1 {
    public static void main(String[] args) {
        //直接赋值创建一个字符串对象
        String s1 = "abc";
        System.out.println(s1);//abc

        //new一个空白的字符串对象
        String s2 = new String();
        System.out.println("@" + s2 + "!");//@!

        //传递一个字符串，根据传递的字符串内容再创建一个新的字符串对象
        String s3 = new String("abc");
        System.out.println(s3);//abc

        //传递一个 字符数组，根据字符数组再创建一个新的字符串对象
        char[] chs = {'a', 'b', 'c', 'd'};
        String s4 = new String(chs);
        System.out.println(s4);//abcd

        //传递一个 字节数组，根据字节数组再创建一个新的字符串对象
        byte[] bytes = {97, 98, 99, 100};
        String s5 = new String(bytes);
        System.out.println(s5);//abcd
        System.out.println();



        //==比较
        //基本数据类型：比较的是数据值
        //引用数据类型：比较的是地址值
        String a1 = "abc";//记录串池中的地址值
        String a2 = "abc";//               复用s1
        System.out.println(a1 == a2);//ture

        String a3 = new String("abc");//记录堆的地址值
        String a4 = new String("abc");//记录堆的地址值
        System.out.println(a3 == a4);//false        比较的是堆的地址值
        System.out.println(a3.equals(a4));//ture    比较字符串对象的内容是否相等
        System.out.println(a3.equalsIgnoreCase(a4));//ture   忽略大小写
        System.out.println(Integer.valueOf(127) == Integer.valueOf(127));//true  若为128，false 超出范围会重新new

        Scanner sr = new Scanner(System.in);
        String a5 = sr.next();//输入abc    本质也是new出来的
        String a6 = "abc";
        System.out.println(a5 == a6);//false
        System.out.println();
        sr.close();// I/O控制流不关闭会一直占用资源

/*
        //Java 中基本类型与包装类型之间手动和自动的转换方式，以及字符串转换为数值的典型方法
        Integer i1 = new Integer(1);//手动装箱：通过构造器创建包装对象
        Integer i2 = new Integer(2);
        int result = i1.intValue() + i2.intValue();//手动拆箱：调用 intValue() 取出 int 值
        Integer i3 = new Integer(result);//再次手动装箱
        Integer i4 = 11;//自动装箱
        int i5 = i1;    //自动拆箱

        int i = Integer.parseInt("123");//转化为int类型    8种封装类中除了Character使用charAt()，都有对应的parseXxx方法，进行类型转化
*/



        //substring用法
        String phoneNumber = "15870679016";
        String part1 = phoneNumber.substring(6, 10);//9016
        String part2 = phoneNumber.substring(3);//70679016

        //replace用法
        String talk = "你玩的真好，别玩了，TMD";
        String newTalk = talk.replace("TMD", "***");
        System.out.println(newTalk);//

        String[] arr = {"TMD", "QNMD", "XXS"};
        for (int i = 0; i < arr.length; i++) {
            String newTalk2 = talk.replace(arr[i], "***");
            System.out.println(newTalk2);//
        }
        System.out.println();



        //常规拼接 + 每次都要创建一个新的字符串，效率低
        //StringBuilder类可以看成一个容器，其内容可变
        StringBuilder sb = new StringBuilder("abc");
        sb.append(1);//abc1  字符串添加方法
        sb.reverse();//1cab  字符串反转方法
        int len = sb.length();//4  获取字符串
        String str = sb.toString();//返回字符串



        //StringJoiner类，高效拼接字符串
        int[] arr2 = {1, 2, 3};
        StringJoiner sj = new StringJoiner(", ", "[", "]");//在每个添加的元素之间加 ,  [ 和 ] 只在首尾出现一次
        for (int i = 0; i < arr2.length; i++) {
            sj.add(arr2[i] + "");
        }
        System.out.println(sj);//[1, 2, 3]
        System.out.println(sj.length());//字符串长度为9

        long s = System.currentTimeMillis();//时间原点(1970年1月1日0点0分0秒)距今的毫秒
        System.out.println(s);



        //正则表达式：校验字符串格式，只能校验单个字符
        String qq = "12345678";
        "a".matches("a-z");//true
        "a".matches("^a-z");//false,        取反
        "a".matches("a-zA-Z");//true,       与
        "ab".matches("a-z[A-Z]]");//true,   或
        "b".matches("a-c&&[b-d]]");//true,  交集
        "a(?i)bc".matches("aBc");//true     忽略大小写

        "a".matches(".");//true .表示任意一个字符(除了\n不行)
        "1".matches("\\d");//true \d表示任意一个数字
        "a".matches("\\D");//true \D表示任意一个非数字
        "a".matches("\\w");//true \w表示任意一个单词字符(字母或数字或_)
        "你".matches("\\W");//true \W表示任意一个非单词字符
        "ab123ab".matches("(.+).+\\1");//true       头尾一致  \\1表示第一组的字符
        "aa123aa".matches("((.)\\2*).+\\1");//true  头尾一至且一样  左括号数表示第几组

        "12345678".matches("\\w{1,10}");//校验字符出现1 ~ 10次
        "15870679016".matches("1[3-9]\\d{9}");//校验手机号，第一位为1，第二位为[3，9]，再9位任意数字
        String regex1 = "2734336647@qq.com";//或者dkls@566.com.cn
        regex1.matches("\\w+@[\\w&&[^_]]{2,6}([a-zA-Z]{2,3}){1,2}");//校验邮箱
        String regex2 = "([01]\\d|2[0-3]):[0-5]\\d:[0-5]\\d";//Alt+A工具选取24小时的正则表达式


        //爬虫
        String text1 = "Java自从95年问世以来，经历了很多版本，目前企业中用的最多的是Java8和Java11," + "abbbbabbab"+
                "因为这两个是长期支持版本，下一个长期支持版本是Java17,相信在未来不久Java17也会逐渐登上历史舞台。";
        Pattern p1 = Pattern.compile("Java\\d{0,2}");//获取正则表达式的对象
        Pattern p3 = Pattern.compile("Java(?:8|11|17)");//                                 全部获取
        Pattern p2 = Pattern.compile("Java(?=8|11|17)");//?为前面的数据Java，=为后面要跟随的数据，但只获取前面的
        Pattern p4 = Pattern.compile("Java(?!8|11|17)");//                                 除此之外的获取
        Pattern p5 = Pattern.compile("ab+");  //abbbb，贪婪爬取
        Pattern p6 = Pattern.compile("ab+？");//ab，非贪婪爬取
        Matcher m = p1.matcher(text1);//m要在text中找出符合p规则的对象
        while (m.find()){          //find()寻找是否有符合规则的字串，返回boolean值，如果有返回true，且底层记录字串的起始位置和结束位置+1(与subString有关)
            String s7 = m.group();//group()会根据find()记录的索引进行字符串的截取(subString)
            System.out.println(s7);
        }


        String text2 = "张三aabbccdd李四fdanggngsa王五";
        text2.replaceAll("[\\w&&[^_]]+","vs");//替换中间的字母为vs
        text2.replaceAll("(.)\\1*","$1");//删除多余字符  $1用于正则表达式外，表示第一组

        text2.split("[\\w&&[^_]]");                      //分割并剔除

    }
}
