package com.hbu.book.practice;

//class bike1
//{
//    public void move()
//    {
//        System.out.println("速度慢的。");
//    }
//}
//
//public class racing_cycle extends bike1{
//    public void move()                                        //继承的关系racing_cycle类重写了move方法
//    {
//        System.out.println("速度快的。");
//    }
//
//    public static void main(String[] args) {
//        racing_cycle rc = new racing_cycle();
//        rc.move();
//    }
//}



//import java.lang.reflect.Method;
//import java.util.ArrayList;
//class math
//{
//    public int add(int i, int j)                            //重载方法add， 参数列表为int型
//    {
//        return i+j;
//    }
//    public float add(float i, float j)                                     //重载方法add， 参数类型为float型
//    {
//        return i+j;
//    }
//
//    public static void main(String[] args) {
//        math m = new math();
//        System.out.println(m.add(1, 2));
//        System.out.println(m.add(1.0f, 2.0f));
//    }
//}



//public class racing_cycle
//{
//    public String color;
//    public String speed;
//
//    public racing_cycle()                                   //无参的构造器
//    {
//
//    }
//    public racing_cycle(String color, String speed)         //有参的构造器
//    {
//        this.color = color;
//        this.speed = speed;
//    }
//
//    public static void main(String[] args) {
//        racing_cycle rc1 = new racing_cycle();
//        racing_cycle rc2 = new racing_cycle();
//
//        if (rc1.equals(rc2))                                //比较对象引用如此rc1和对象引用rc2的值是否相等
//        {
//            System.out.println("两个对象的值相等");
//        }
//        else
//        {
//            System.out.println("两个对象的值不相等");
//        }
//    }
//}



//public class racing_cycle
//{
//    public final static int i = 1;                          //final修饰不能被继承，不能被重写，，，，，adstract修饰不能实例化
//
//    public static void main(String[] args) {
//        racing_cycle rc = new racing_cycle();
//        System.out.println(i);
//    }
//}
//enum colors{green, yellow}                                  //声明一个枚举类型，名字为colors
//public class racing_cycle
//{
//    public colors color;
//    public String speed;
//
//    public racing_cycle(colors color, String speed)         //racing_cycle类的两个参数的构造器
//    {
//        this.color = color;
//        this.speed = speed;
//    }
//
//    public String toString()                                //重写了object类的toString方法
//    {
//        String emp = "";                                    //创建一个String类型的临时成员变量emp
//        switch(color)
//        {
//            case green:
//                emp = "绿色";
//                break;
//            case yellow:
//                emp = "黄色";
//                break;
//        }
//        return emp + ":" + speed;
//    }
//
//    public static void main(String[] args) {
//        racing_cycle rc = new racing_cycle(colors.green, "快的");
//        System.out.println(rc);                                                 //打印，并显示重写后的toString方法
//    }
//}



//import java.until.ArrayList;
//public class racing_cycle
//{
//    public String n = "100";
//
//    public static void main(String[] args) {
//        racing_cycle rc = new racing_cycle();
//        ArrayList al = new ArrayList();
//        al.add(rc.n);
//        String s = (String)al.get(0);                         //al.add方法返回的是Object类型，而赋值的对象为Stirng类型，所以要转型
//        System.out.println(s);
//    }
//}



//import java.until.ArrayList;
//public class racing_cycle
//{
//    public String n = "100";
//
//    public static void main(String[] args) {
//        racing_cycle rc = new racing_cycle();
//        ArrayList<String> al = new ArrayList<String>();       //提前转型
//        al.add(rc.n);
//        String s = al.get(0);
//        System.out.println(s);
//    }
//}
/////////////



//class Father {
//    public String name;
//    public int age;
//    public String eye;
//    public String height;
//    public String cutis;
//
//    public Father() {
//
//    }
//
//    public Father(String name, int age) {
//        this.name = name;
//        this.age = age;
//    }
//
//    public String toString() {
//        String emp = name + "" + age;
//        return emp;
//    }
//}
//
//public class Son extends Father
//{
//    public String spectacle_frame;
//    public Son()
//    {
//
//    }
//    public Son(String spectacle_frame)
//    {
//        this.spectacle_frame = spectacle_frame;
//    }
//
//    public void getMes_a()
//    {
//        System.out.println(spectacle_frame);
//    }
//
//    public static void main(String[] args) {
//        Father f = new Father("father", 40);
//        System.out.println(f);
//        Son s = new Son("blue");
//        s.name = "Son";
//        s.age = 15;
//        System.out.println(s);
//        s.getMes_a();
//    }
//}



//class Father
//{
//    static  door getMes3()
//    {
//        return new door();
//    }
//}
//
//public class Son extends Father {
//    static public wood_Door getMes3()
//    {
//        return new wood_Door();
//    }
//
//    public static void main(String[] args) {
//        Son m = new Son();                   //若为Father m = new Son()，则输出door类
//        System.out.println(m.getMes3());
//    }
//}



//class fruit
//{
//    public void getMes()
//    {
//        System.out.println("fruit父类");
//    }
//}
//
//class apple extends fruit                               //
//{
//    public void getMes()
//    {
//        System.out.println("apple子类");
//    }
//}
//class orange extends fruit                              //多态
//{
//    public void getMes()
//    {
//        System.out.println("orange子类");
//    }
//}
//
//public class Son
//{
//    public void show(fruit f)
//    {
//        f.getMes();
//    }
//
//    public static void main(String[] args) {
//        Son s = new Son();
//        fruit f = new fruit();
//        apple a = new apple();
//        orange o = new orange();
//
//        s.show(f);
//        s.show(a);
//        s.show(o);
//    }
//}
/////////////




//public class bike
//{
//    private String name;            //定义私有类型的String类型的成员变量
//    private String color;
//    private String size;
//
//    public String getName()                 //get方法取得name，color，size值
//    {
//        return name;
//    }
//    public String getColor()
//    {
//        return color;
//    }
//    public String getSize()
//    {
//        return size;
//    }
//
//    public void setName(String name)        //通过set方法来设置name，color，size值
//    {
//        this.name = name;
//    }
//    public void setColor(String color)
//    {
//        this.color = color;
//    }
//    public void setSize(String size)
//    {
//        this.color = color;
//    }
//}



//public class test                               //test类描述如何进行封装
//{
//    public static void main(String[] args)
//    {
//        bike b = new bike();
//        b.setName("自行车");
//        b.setColor("黄色");
//        b.setSize("26尺寸");
//        String name = b.getName();
//        String color = b.getColor();
//        String size = b.getSize();
//
//        System.out.println(name + ":" + color + ":" + size);
//    }
//}



//从n个数中抽出k个不同的数
//import java.util.Arrays;
//import java.util.Scanner;
////import java.util.*；
//public class test
//{
//    public static void main(String[] args)
//    {
//        Scanner in = new Scanner(System.in);
//        System.out.print("How many number do you need to draw?");
//        int k = in.nextInt();
//
//        System.out.print("What is the hightest number you can draw?");
//        int n = in.nextInt();
//
//        int[] numbers = new int[n];
//        for (int i = 0; i < numbers.length; i++)
//            numbers[i] = i + 1;
//
//        int[] result = new int[k];
//        for (int i = 0; i < result.length; i++)
//        {
//            int r = (int) (Math.random() * n);          //random方法返回[0,1)的一个书数，再乘n，得到[0,n)的一个数
//            result[i] = numbers[k];
//            numbers[r] = numbers[n - 1];                //用数组最后一个数覆盖抽到的数，再n-1
//            n--;
//        }
//        Arrays.sort(result);
//        System.out.print("Bet the following combination. It'll make you rich.");
//        for (int r : result)
//            System.out.println(r);
//    }
//}



//LocalDate 的一些用法
//import java.util.*;
//import java.time.*;
//import java.lang.*;
//public class test
//{
//    public static void main(String[] args) {
//        LocalDate birthday = LocalDate.of(2001, 9, 22);
//        System.out.println(birthday);
//        int year = birthday.getYear();
//        int month = birthday.getMonthValue();           //需要转换为int型，+ Value
//        int day = birthday.getDayOfMonth();
//
//        LocalDate nowTime = birthday.plusDays(1000);
//        System.out.println(nowTime);
//    }
//}



//打印本月的日历
//import java.time.*;
//public class test
//{
//    public static void main(String[] args) {
//        LocalDate date = LocalDate.now();
//        int month = date.getMonthValue();
//        int today = date.getDayOfMonth();
//
//        date = date.minusDays(today-1);                     //生成当前日期之后或之前n 天的日期，，，将date 设置为这个月的第一天
//        DayOfWeek weekday = date.getDayOfWeek();
//        int value = weekday.getValue();                     //得到星期几这个数字
//
//        System.out.println("Mon Tue Wed Thu Fri Sat Sun");
//        for (int i = 1; i < value; i++)
//            System.out.println("    ");
//        while (date.getMonthValue() == month)
//        {
//            System.out.printf("%3d", date.getDayOfMonth());
//            if (date.getDayOfMonth() == today)              //如果date 为当前日期，则用一个* 标记
//                System.out.print("*");
//            else
//                System.out.println(" ");
//            date = date.plusDays(1);
//            if (date.getDayOfWeek().getValue() == 1)
//                System.out.println();
//        }
//        if (date.getDayOfWeek().getValue() != 1)
//            System.out.println();
//    }
//}



//import java.time.*;
//public class test
//{
//    public static void main(String[] args) {
//        Employee[] staff = new Employee[3];
//        staff[0] = new Employee("Joe", 7500, 1985, 5, 12);
//        staff[1] = new Employee("Toryy", 8000, 1986, 6, 12);
//        staff[2] = new Employee("Bob", 9000, 1987, 7, 12);
//
//        for (Employee e : staff)
//        {
//            e.raiseSalaryOfPercent(10);
//        }
//        for (Employee e : staff)
//            System.out.println("name = " + e.getName() + " Salary = " + e.getSalary() + " getHireDay = " + e.getHireDay());
//    }
//}
//
//class Employee
//{
//    private String name;
//    private double salary;
//    private LocalDate hireDay;
//
//    public Employee(String n, double s, int year, int month, int day)
//    {
//        name = n;
//        salary = s;
//        hireDay = LocalDate.of(year, month, day);
//    }
//
//    public String getName() {
//        return name;
//    }
//    public Double getSalary(){
//        return salary;
//    }
//    public LocalDate getHireDay(){
//        return hireDay;
//    }
//
//    public void raiseSalaryOfPercent(double percent)
//    {
//        double raise = salary * percent / 100;
//        salary += raise;
//    }
//}



//import java.util.*;
//class test
//{
//    public static void main(String[] args) {
//        var staff = new Employee[3];
//        staff[0] = new Employee("Joe", 4000);
//        staff[1] = new Employee(5000);
//        staff[2] = new Employee();
//
//        for (Employee e : staff)
//            System.out.println("name = " + e.getName() + " id = " + e.getId() + " salary = " + e.getSalary());
//    }
//}
//
//class Employee
//{
//    private int id;
//    private String name = "";
//    private double salary;
//
//    static
//    {
//        var generator = new Random();
//        nextId = generator.nextInt(1000);
//    }
//    {
//        id = nextId;
//        nextId++;
//    }
//
//    public Employee(String aName ,double aSalary)           //三个同名的方法
//    {
//        name = aName;
//        salary = aSalary;
//    }
//    public Employee(double s)
//    {
//        this("Employee #" + nextId , s);
//    }
//    public Employee()
//    {
//    }
//
//    public String getName()
//    {
//        return name;
//    }
//    public double getSalary()
//    {
//        return salary;
//    }
//    public int getId()
//    {
//        return id;
//    }
//}



//import java.time.*;
//public class test
//{
//    public static void main(String[] args) {
//        Managers boss = new Managers("Joe", 7000, 1985, 5, 12);
//        boss.setBonus(5000);
//
//        Employee[] staff = new Employee[3];
//        staff[0] = boss;
//        staff[1] = new Employee("Toryy", 8000, 1986, 6, 12);
//        staff[2] = new Employee("Bob", 9000, 1987, 7, 12);
//
//        for (Employee e: staff)
//            System.out.println("name = "+ e.getName()+ ", salary = "+ e.getSalary()+ ", hireDay = "+ e.getHireDay());
//    }
//}
//
//class Employee
//{
//    private String name;
//    private double salary;
//    private LocalDate hireDay;
//
//    public Employee(String aName, double aSalary, int year, int month, int day)
//    {
//        this.name = aName;
//        this.salary = aSalary;
//        hireDay = LocalDate.of(year, month, day);
//    }
//
//    public String getName() {
//        return name;
//    }
//    public double getSalary() {
//        return salary;
//    }
//    public LocalDate getHireDay() {
//        return hireDay;
//    }
//
//}
//
//class Managers extends Employee
//{
//    private double bonus;
//    public Managers(String name, double aSalary, int year, int month, int day)
//    {
//        super(name, aSalary, year, month, day);             //super 用于调用Employee类 中的构造器
//        bonus = 0;
//    }
//    public double getSalary()
//    {
//        double baseSalary = super.getSalary();              //super 用于调用Employee类 中的getSalary方法， 防止死锁
//        return baseSalary + bonus;
//    }
//    public void setBonus(double aBonus)
//    {
//        bonus = aBonus;
//    }
//}



//import java.time.*;
//public class test
//{
//    public static void main(String[] args) {
//        var people =new Person[3];
//        people[0] = new Employee("Joe", 7500, 1985, 5, 12);
//        people[1] = new Student("Toryy", "computer");
//        people[2] = new Employee("Bob", 9000, 1987, 7, 12);
//
//        for (Person p : people)
//            System.out.println(p.getName() + ", " + p.getDescription());
//    }
//}
//
//class Person
//{
//    private String name;
//
//    public String getDescription() {                //或者用abstract关键字， 即可不用返回值
//        return null;
//    }
//
//    public Person(String aName) {
//        this.name = aName;
//    }
//    public String getName() {
//        return name;
//    }
//}
//
//class Employee extends Person
//{
//    private double salary;
//    private LocalDate hireDay;
//
//    public Employee(String aName, double aSalary, int year, int month, int day) {
//        super(aName);
//        this.salary = aSalary;
//        hireDay = LocalDate.of(year, month, day);
//    }
//
//    public double getSalary()
//    {
//        return salary;
//    }
//    public LocalDate getHireDay()
//    {
//        return hireDay;
//    }
//    public String getDescription()
//    {
//        return String.format("an employee with a salary of $%.2f", salary);
//    }
//}
//
//class Student extends Person
//{
//    private String major;
//
//    public Student(String aName, String major)
//    {
//        super(aName);
//        this.major = major;
//    }
//
//    public String getDescription()
//    {
//        return "a student majoring in " + major;
//    }
//}



