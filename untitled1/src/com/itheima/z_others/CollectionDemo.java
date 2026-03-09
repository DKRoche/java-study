package com.itheima.z_others;

import java.util.*;

/*
Collection是单列集合的顶层接口，所有方法被List和Set系列集合共享
                          List集合：添加的元素是有序，可重复，有索引   ArrayList, LinkedList, Vector
                          Set集合：添加的元素是无序，不重复，无索引    HashSet, TreeSet
*/
public class CollectionDemo {
   public static void main(String[] args) {
/*
        public boolean add(E, e);                   添加
        public void clear();                        清空
        public boolean remove(E, e);                删除
        public boolean contains(Object obj);        判断是否包含
        public boolean isEmpty();                   判断是否为空
        public int size();                          集合长度
*/


       Collection<String> coll1 = new ArrayList<>();
       //如果往List系列集合中添加元素，方法永远返回true，因为List系列的集合允许元素重复
       //如果往Set系列集合中添加元素，方法不一定返回true，因为Set系列的集合不允许元素重复，重复则返回false
       coll1.add("aaa");
       System.out.println(coll1);
       boolean result1 = coll1.contains("aaa");//true
       coll1.clear();


       //哈希值：由hashCode方法算出来的int类型的整数
       //       1.如果没有重写hashCode方法，不同对象计算出的哈希值是不同的（由地址值计算而来）
       //       2.如果重写了hashCode方法，不同对象只要属性值相同，计算出的哈希值就是一样的（哈希碰撞除外）
       Student s1 = new Student("张三", 23);
       Student s2 = new Student("张三", 23);
       Student s3 = new Student("张三", 23);
       System.out.println(s1.hashCode());//
       System.out.println(s2.hashCode());//二者一样，但未重写hash()和equals()方法前，两个哈希值不同

/*
       HashSet:采用哈希表存储数据(数组 + 链表 + 红黑树)
               先创建一个默认长度为16，默认加载因子为0.75的数组table，
               根据添加元素的哈希值和数组长度计算存入的位置 int index = (数组长度 - 1) & 哈希值;
               再判断当前位置若为null则直接存入，若不为null则调用equals方法比较属性值，一样则不存，不一样则挂在老元素下面，，当链表长度超过8且数组长度>=64时转化为红黑树
               (LinkedHashSet:有序，不重复，无索引  适用于要求去重且有序)
*/
       Student s4 = new Student("李四", 24);
       Student s5 = new Student("王五", 25);
       HashSet<Student> hs = new HashSet<>();
       hs.add(s1);
       hs.add(s2);
       hs.add(s4);
       hs.add(s5);
       System.out.println(hs);//张三，李四，王五

/*
       TreeSet:可排序，不重复，无索引  (对数值类型直接从小到大排序，对字符串类型则转化为ASCII码表再排序)
               底层基于红黑树实现排序，增删改查性能好
*/
       //数值类型直接从小到大排序
       TreeSet<Integer> ts1 = new TreeSet<>();
       ts1.add(2);
       ts1.add(1);
       ts1.add(3);
       System.out.println(ts1);//[1, 2, 3]

       //按三人年龄进行排序                          1.默认排序：实现Comparable接口(187行)指定比较规则
       TreeSet<Student> ts2 = new TreeSet<>();
       ts2.add(s3);
       ts2.add(s4);
       ts2.add(s5);
       System.out.println(ts2);//张三，李四，王五

       //排序需求，按长度排序，长度一样按首字母排序       2.比较器排序：实现接口类对象，自己写排序规则
       TreeSet<String> ts3 = new TreeSet<>(new Comparator<String>() {
           @Override
           public int compare(String o1, String o2) {
               int i = o1.length() - o2.length();
               i = i == 0 ? o1.compareTo(o2) : i;//若i为0说明长度一样，调用compareTo方法比较首字母，若i不为0长度不一致则返回i
               return i;
           }
       });
       ts3.add("h");
       ts3.add("ab");
       ts3.add("cd");
       ts3.add("efg");
       System.out.println(ts3);


       //collection系列集合三种通用的遍历方式：
       //1.迭代器遍历：遍历时不能用集合的方法进行增加或删除，结束后可用
       Collection<String> coll3 = new ArrayList<>();
       coll3.add("aaa");
       coll3.add("bbb");
       coll3.add("ccc");
       coll3.add("ddd");

       //获取迭代器对象
       Iterator<String> it2 = coll3.iterator();
       //判断当前指针是否有元素(配套使用)
       while(it2.hasNext()){
           //获取元素并移动指针(配套使用)
           String str = it2.next();
           System.out.println(str);
       }


       //2.增强for遍历：简化迭代器书写  只用于单列集合和数组  s表示第三方变量，修改不会改变集合中原有的数据
       for(String s : coll3){
           s = "qqq";
           System.out.println(s);
       }
       System.out.println(coll3);//输出[aaa, bbb, ccc, ddd]


       //3.Lambda遍历：
       coll3.forEach(s -> System.out.println(s));
    }
}


class Student implements Comparable<Student>{
    private String name;
    private int age;


    public Student() {
    }

    public Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    /**
     * 获取
     * @return name
     */
    public String getName() {
        return name;
    }

    /**
     * 设置
     * @param name
     */
    public void setName(String name) {
        this.name = name;
    }

    /**
     * 获取
     * @return age
     */
    public int getAge() {
        return age;
    }

    /**
     * 设置
     * @param age
     */
    public void setAge(int age) {
        this.age = age;
    }

    //重写hashCode方法
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return age == student.age && Objects.equals(name, student.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }

    public String toString() {
        return "Student{name = " + name + ", age = " + age + "}";
    }

    //重写排序规则(TreeSet使用)
    @Override
    public int compareTo(Student o) {
        return this.getAge() - o.getAge();//红黑树，负数放左边正数放右边零不作处理
    }
}