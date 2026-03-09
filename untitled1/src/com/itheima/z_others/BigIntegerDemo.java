package com.itheima.z_others;

import java.math.BigInteger;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.Random;
public class BigIntegerDemo {
    public static void main(String[] args) {
/*
        public BigInteger(int num, Random rnd)      获取随机大整数，范围[0 ~ 2的num次方)
        public BigInteger(String val)               获取指定的大整数
        public BigInteger(String val, int radix)    获取指定进制的大整数

        public static BigInteger valueOf(long val)  静态方法获取BigInteger的对象，对象一旦创建里面的数据不能发生改变.进行计算则产生一个新对象
                                                    优化：取值范围在long内，[-16, 16]的值提前创建可被直接调用
*/

        Random r = new Random();
        BigInteger bd1 = new BigInteger(4, r);
        BigInteger bd2 = new BigInteger("123456789");//123456789
        BigInteger bd3 = new BigInteger("11", 2);//3

        BigInteger bd4 = BigInteger.valueOf(16);
        BigInteger bd5 = BigInteger.valueOf(20);
        BigInteger result = bd4.add(bd5);
        System.out.println(bd4);//16
        System.out.println(result);//36，创建了一个新的BigInteger对象赋值36

        bd1.intValue();//返回整数类型



/*
        public BigDecimal(double val)
        public BigDecimal(String val)

        public static BigDecimal valueOf(double val)    取值在[0,11)的值提前创建可被直接调用
*/

        BigDecimal bd6 = new BigDecimal(1.01);//1.010000 ~ ...不精确
        BigDecimal bd7 = new BigDecimal("1.01");//1.01，     创建多的小数

        BigDecimal bd8 = BigDecimal.valueOf(10.3251);//10.3251， 创建少的小数

        BigDecimal bd9 = bd8.divide(bd7,2, RoundingMode.HALF_UP);//保留2位小数，四舍五入
    }
}
