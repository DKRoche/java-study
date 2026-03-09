package com.itheima.Method;

import java.util.ArrayList;
import java.util.Objects;
import java.util.Scanner;

public class test44 {
    static ArrayList<Student> list_Student = new ArrayList<Student>();
    private static final String ADD_STUDENT = "1";
    private static final String DELETE_STUDENT = "2";
    private static final String UPDATE_STUDENT = "3";
    private static final String QUERY_STUDENT = "4";
    private static final String EXIT = "5";

    static{
        list_Student.add(new Student("3333", "王五", 20, "某地"));
    }

    public static void startStudentSystem() {
        Scanner sc = new Scanner(System.in);
        loop:
        while (true) {
            System.out.println("---------------------欢迎来到学生管理系统---------------------------");
            System.out.println("1:添加学生");
            System.out.println("2:删除学生");
            System.out.println("3:修改学生");
            System.out.println("4:查询学生");
            System.out.println("5:退出");
            System.out.println("请输入您的查询：");

            String choose = sc.next();
            switch (choose) {
                case ADD_STUDENT -> addStudent(list_Student);
                case DELETE_STUDENT -> deleteStudent(list_Student);
                case UPDATE_STUDENT -> updateStudent(list_Student);
                case QUERY_STUDENT -> queryStudent(list_Student);
                case EXIT -> {
                    System.out.println("退出 ");
                    break loop;//跳出外循环loop
                    //System.exit(0);//停止虚拟机运行
                }
                default -> System.out.println("没有这个选项。");
            }
        }
    }

    //对应方法
    private static void addStudent(ArrayList<Student> list) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("请输入学生的ID: ");
            String id = sc.next();
            boolean flags = contains_2(list, id);//如果已存在id,则返回true
            if (flags) {
                System.out.println("id已存在，请重修输入：");
            } else {
                break;
            }
        }
        System.out.println("请输入学生的名字: ");
        String name = sc.next();
        System.out.println("请输入学生的年龄: ");
        int age = sc.nextInt();
        System.out.println("请输入学生的地址: ");
        String address = sc.next();
        String id = sc.next();

        Student newStu = new Student(id, name, age, address);
        list.add(newStu);
        System.out.println("学生信息添加成功.");
    }

    private static void deleteStudent(ArrayList<Student> list) {
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入要删除的id：");
        String id = sc.next();
        int index = getIndex(list, id);
        if (index >= 0) {
            list.remove(index);
            System.out.println("id为" + id + "的学生删除成功");
        } else {
            System.out.println("id不存在，删除失败");
        }
    }

    private static void updateStudent(ArrayList<Student> list) {
        Scanner sc = new Scanner(System.in);
        String id = sc.next();
        int inDex = getIndex(list, id);
        if (inDex >= 0) {
            Student stu = list.get(inDex);
            System.out.println("请修改学生的名字: ");
            String name = sc.next();
            stu.setName(name);
            System.out.println("请修改学生的年龄: ");
            int age = sc.nextInt();
            stu.setAge(age);
            System.out.println("请修改学生的地址: ");
            String address = sc.next();
            stu.setAddress(address);

            System.out.println("修改成功：");
            System.out.println(stu);
        } else {
            System.out.println("id不存在，修改失败");
        }
    }

    private static void queryStudent(ArrayList<Student> list) {
        System.out.println("查询学生");
        if (list.size() == 0) {
            System.out.println("无信息查询");
        } else {
            System.out.println("id\t姓名\t年龄\t地址");
            for (int i = 0; i < list.size(); i++) {
                Student st = list.get(i);
                System.out.println(st.getId() + "\t" + st.getName() + "\t" +
                        st.getAge() + "\t" + st.getAddress() + "\t");
            }
        }
        System.out.println();
    }

    private static boolean contains_2(ArrayList<Student> list, String id) {
        for (int i = 0; i < list.size(); i++) {
            String sid = list.get(i).getId();
            if (sid.equals(id)) {
                return true;
            }
        }
        return false;
    }

    private static int getIndex(ArrayList<Student> list, String id) {
        for (int i = 0; i < list.size(); i++) {
            String sid = list.get(i).getId();
            if (sid.equals(id)) {
                return i;
            }
        }
        return -1;
    }
}

class Student{
        private String id;
        private String name;
        private int age;
        private String address;

        public Student(){
        }

        public Student(String id, String name, int age, String address){
            this.id = id;
            this.name = name;
            this.age = age;
            this.address = address;
        }

        public void setId(String id){ this.id = id; }
        public String getId(){ return id; }
        public void setName(String name){ this.name = name; }
        public String getName(){ return name; }
        public void setAge(int age){ this.age = age; }
        public int getAge(){ return age;}
        public void setAddress(String address){ this.address = address; }
        public String getAddress(){ return address;}
    }

