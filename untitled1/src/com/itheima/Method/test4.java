package com.itheima.Method;

//学生登入系统
import java.util.Objects;
import java.util.Random;
import java.util.Scanner;
import java.util.ArrayList;
public class test4 {
    static ArrayList<User> list_User = new ArrayList<User>();
    static{
        list_User.add(new User("张三", "it001", "1111", "1111 1111"));
        list_User.add(new User("李四", "it002", "2222", "2222 2222"));
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.println("欢迎来到学生登陆界面");
            System.out.println("请选择操作：1.登入 2.注册 3.忘记密码 ");
            String choose = sc.next();
            switch (choose) {
                case "1" -> login(list_User);
                case "2" -> register(list_User);
                case "3" -> forgetPassword(list_User);
                case "4" -> {
                    System.out.println("退出");
                    System.exit(0);
                }
                default -> System.out.println("没有这个选项");
            }
        }
    }


    private static void login(ArrayList<User> list_User){
        Scanner sc = new Scanner(System.in);
        for (int i = 0; i < 3; i++) {
            System.out.println("请输入用户名：");
            String userName = sc.next();
            boolean flags5 = contains_1(list_User, userName);
            if (!flags5){
                System.out.println("用户名" + userName + "未注册，请先注册再登入");
                return;
            }

            System.out.println("请输入密码：");
            String password = sc.next();

            while (true) {
                String rightcode = getCode();
                System.out.println("当前正确的验证码为：" + rightcode);
                System.out.println("请输入验证码：");
                String code = sc.next();
                if (code.equalsIgnoreCase(rightcode)){
                    System.out.println("验证码正确");
                    break;
                }
                else{
                    System.out.println("验证码错误");
                    continue;
                }
            }

            User userInfo = new User(userName,password,null,null);
            boolean result = checkUserInfo(list_User, userInfo);
            if (result){
                System.out.println("登入成功，开始使用学生管理系统");
                test44 ss = new test44();
                ss.startStudentSystem();
                break;
            }
            else{
                System.out.println("登入失败，用户名或密码错误");
                if (i == 2){
                    System.out.println("当前账号" + userName + "被锁定");
                }
                else{
                    System.out.println("用户名或密码错误，还剩下" + (2 - i) + "次机会");
                }
            }
        }

    }

    private static void register(ArrayList<User> list_User){
        Scanner sc = new Scanner(System.in);
        String userName;
        String password;
        String personId;
        String phoneNumber;
        while (true) {
            userName = sc.next();
            boolean flags1 = checkUserName(userName);
            if (!flags1){
                System.out.println("格式不满足条件");
                continue;
            }

            boolean flags2 = contains_1(list_User, userName);
            if (flags2){
                System.out.println("用户名" + userName + "已存在，请重新注册");
            }
            else{
                System.out.println("用户名" + userName + "可用");
                break;
            }
        }

        while (true) {
            System.out.println("请输入密码：");
            password = sc.next();
            System.out.println("请再次输入密码:");
            String againPassword = sc.next();
            if (!password.equals(againPassword)){
                System.out.println("两次密码输入不一致，请重修输入");
                continue;
            }
            else{
                System.out.println("两次密码输入一致");
                break;
            }
        }

        while (true) {
            System.out.println("请输入身份号密码：");
            personId = sc.next();
            boolean flags3 = checkPersonId(personId);
            if (flags3){
                System.out.println("身份证号码满足要求");
                break;
            }
            else{
                System.out.println("身份证号码有误，请重新输入");
                continue;
            }
        }

        while (true) {
            System.out.println("请输入手机号码：");
            phoneNumber = sc.next();
            boolean flags4 = checkPhoneNumber(phoneNumber);
            if (flags4){
                System.out.println("手机号码正确");
                break;
            }
            else{
                System.out.println("手机号码错误，请重新输入");
                continue;
            }
        }

        User u = new User(userName, password,personId,phoneNumber);
        list_User.add(u);
        System.out.println("注册成功");

        printList(list_User);
    }

    private static void forgetPassword(ArrayList<User> list_User){
        Scanner sc = new Scanner(System.in);
        System.out.println("请输入用户名");
        String userName = sc.next();
        boolean flags6 = contains_1(list_User, userName);
        if (!flags6){
            System.out.println("当前用户" + userName + "未注册，请先注册");
            return;
        }

        System.out.println("请输入身份证号码：");
        String personId = sc.next();
        System.out.println("请输入手机号码：");
        String phoneNumber = sc.next();

        int index = findIndex(list_User, userName);//得到对象集合的索引值
        User user = list_User.get(index);
        if (!(user.getPersonID().equalsIgnoreCase(personId) && user.getPhoneNumber().equalsIgnoreCase(phoneNumber))){
            System.out.println("身份证号码或手机号码输入错误，不能修改密码");
            return;
        }

        String password;
        while (true) {
            System.out.println("请输入新的密码：");
            password = sc.next();
            System.out.println("请在此输入新的密码：");
            String againPassword = sc.next();
            if (password.equals(againPassword)){
                System.out.println("两次密码输入一致");
                break;
            }
            else{
                System.out.println("两次密码输入不一致");
                continue;
            }
        }

        user.setPassword(password);
        System.out.println("密码修改完毕");
    }


    private static boolean checkUserName(String userName){
        int len = userName.length();
        if (len < 3 || len > 15){
            return false;
        }
        for (int i = 0; i < len; i++) {
            char c = userName.charAt(i);
            if (!((c >= 'a' && c <= 'z') || (c >= 'A' && c<= 'Z') || (c >= '0' && c <= '9'))){      //确认输入userName为数字或字母
                return false;
            }
        }

        int count = 0;
        for (int i = 0; i < len; i++) {
            char c = userName.charAt(i);
            if ((c >= 'a' && c <= 'z') || (c >= 'A' && c <= 'Z')) {     //确认输入的userName不是纯数字
                count++;
                break;
            }
        }
        return count > 0;   //count大于零则为有字母，返回true
    }

    private static boolean contains_1(ArrayList<User> list_user, String username) {
        for (int i = 0; i < list_user.size(); i++) {
            User user = list_user.get(i);
            String rightUserName = user.getUsername();
            if (rightUserName.equals(username)){
                return true;
            }
        }
        return false;       //当循环结束，比对完集合的用户没有一样的。返回false
    }

    private static boolean checkPersonId(String personId){
        if (!(personId.length() == 18)){
            return false;
        }

        if (personId.startsWith("0")){
            return false;
        }

        for (int i = 0; i < personId.length() - 1; i++) {
            char c = personId.charAt(i);
            if (!(c >= '0' && c <= '9')){
                return false;
            }
        }

        char endChar = personId.charAt(personId.length() - 1);
        if ((endChar >= '0' && endChar <= '9') || (endChar =='x') || (endChar == 'X')){
            return true;
        }
        else{
            return false;
        }
    }

    private static boolean checkPhoneNumber(String phoneNumber){
        if (!(phoneNumber.length() == 11)){
            return false;
        }

        if (phoneNumber.startsWith("0")){
            return false;
        }

        for (int i = 0; i < phoneNumber.length(); i++) {
            char c = phoneNumber.charAt(i);
            if (!(c >= '0' && c<= '9')){
                return false;
            }
        }
        return true;
    }

    private static void printList(ArrayList<User> list_User){
        for (int i = 0; i < list_User.size(); i++) {
            User user = list_User.get(i);
            System.out.println(user.getUsername() + ", " + user.getPassword() + ", "
                    + user.getPersonID() + ", " + user.getPhoneNumber());
        }
    }

    private static String getCode(){        //得到一个长度为5的字符串，4个字母1个数字
        ArrayList<Character> list = new ArrayList<>();
        //创建字母池，26个大写字母 + 26个小写字母
        for (int i = 0; i < 26;i++){
            list.add((char)('a' + i));
            list.add((char)('A' + i));
        }

        StringBuilder sb = new StringBuilder();
        Random r = new Random();
        for (int i = 0; i < 5; i++){
            int index =r.nextInt(list.size());//随机索引0-51
            char c = list.get(index);
            sb.append(c);
        }

        int number = r.nextInt(10);//随机生成0-9数字
        char[] arr = sb.toString().toCharArray();//转为字符串，再转为字符数组
        int randomIndex = r.nextInt(5);
        arr[randomIndex] = (char)(number + '0');
        return new String(arr);
    }

    private static boolean checkUserInfo(ArrayList<User> list_User , User userInfo){
        for (int i = 0; i < list_User.size(); i++) {
            User user = list_User.get(i);
            if (user.getUsername().equals(userInfo.getUsername()) && user.getPassword().equals(userInfo.getPassword())){
                return true;
            }
        }
        return false;
    }

    private static int findIndex(ArrayList<User> list_User, String userName){
        for (int i = 0; i < list_User.size(); i++) {
            User user = list_User.get(i);
            if (user.getUsername().equals(userName)){
                return i;
            }
        }
        return -1;
    }
}


class User{
    private String username;
    private String password;
    private String personID;
    private String phoneNumber;

    public User() {
    }

    public User(String username, String password, String personID, String phoneNumber) {
        this.username = username;
        this.password = password;
        this.personID = personID;
        this.phoneNumber = phoneNumber;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public String getPersonID() {
        return personID;
    }

    public void setPersonID(String personID) {
        this.personID = personID;
    }

    public String getPhoneNumber() {
        return phoneNumber;
    }

    public void setPhoneNumber(String phoneNumber) {
        this.phoneNumber = phoneNumber;
    }
}

