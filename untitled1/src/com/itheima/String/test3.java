package com.itheima.String;

//金额转成大写
import java.util.Scanner;
public class test3 {
    public static void main(String[] args) {
        Scanner sr = new Scanner(System.in);
        int money;
        while (true) {
            System.out.println("请输入一个金额：");
            money = sr.nextInt();
            if (money >= 0 && money < 1000000)
                break;
            else
                System.out.printf("金额错误");
        }

        String moneystr = "";
        while (true){
            int ge = money % 10;
            String capitalNumber = getCapitalNumber(ge);
            money = money / 10;
            if (money == 0)
                break;
            moneystr = capitalNumber + moneystr;
            System.out.printf(moneystr);

            String arr[] = {"佰", "什", "萬", "仟", "佰", "什", "元"};
            String result = "";
            for (int i = 0; i < moneystr.length(); i++) {
                char c= moneystr.charAt(i);
                result = result + c + arr[i];
            }
            System.out.println(result);
        }
    }

    public static String getCapitalNumber(int number){
        String[] arr = new String[]{"零", "壹", "贰", "叁", "伵", "伍", "陆", "柒", "捌", "玖"};
        return arr[number];
    }
}