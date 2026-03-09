package com.itheima.ArrArraylist;

import java.util.Arrays;
import java.util.Comparator;

//对三个girl进行排序，依次按年龄，身高，名字排序
public class test3 {
    public static void main(String[] args) {
        Girl g1 = new Girl("小红",16,165.0);
        Girl g2 = new Girl("小绿",17,170.0);
        Girl g3 = new Girl("小蓝",18,175.0);

        Girl[] arr = {g1, g2, g3};
        Arrays.sort(arr, new Comparator<Girl>() {
            @Override
            public int compare(Girl o1, Girl o2) {
                double temp = o1.getAge() - o2.getAge();
                temp = temp == 0 ? o1.getHeight() - o2.getHeight() : temp;
                temp = temp == 0 ? o1.getName().compareTo(o2.getName()) : temp;

                if (temp > 0) {
                    return 1;
                } else if (temp < 0) {
                    return -1;
                } else{
                    return 0;
                }
            }
        });


        System.out.println(Arrays.toString(arr));
    }
}


class Girl{
    private String name;
    private int age;
    private double height;


    public Girl() {
    }

    public Girl(String name, int age, double height) {
        this.name = name;
        this.age = age;
        this.height = height;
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

    /**
     * 获取
     * @return height
     */
    public double getHeight() {
        return height;
    }

    /**
     * 设置
     * @param height
     */
    public void setHeight(double height) {
        this.height = height;
    }

    public String toString() {
        return "Girl{name = " + name + ", age = " + age + ", height = " + height + "}";
    }
}
