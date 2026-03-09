package com.itheima.z_others;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.time.*;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.Calendar;
import java.util.Date;
import java.util.Set;

public class DateDemo {
    public static void main(String[] args) throws ParseException {
        /*
            JDK7
        */
        Date d1 = new Date();//获取当前时间
        Date d2 = new Date(0L);//时间原点1976年
        long time = d2.getTime();
        time = time + 1000*60*60*24*365L;//加一年
        d2.setTime(time);
        System.out.println(d2);//1971年


        SimpleDateFormat sdf1 = new SimpleDateFormat();
        Date d3 = new Date(0L);
        String str1 = sdf1.format(d3);//默认格式 1970/1/1 上午8:00
        SimpleDateFormat sdf2 = new SimpleDateFormat("yyyy年MM月dd日 HH:mm:ss");
        Date d4 = new Date(0L);
        String str2 = sdf2.format(d4);//设置格式  1970年1月1日 08:00:00


        String str3 = "2022-11-11 11:11:11";
        SimpleDateFormat sdf3 = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
        Date date = sdf3.parse(str3);//解析  (字符串 -> 日期对象)


        //calendar类  抽象类 存储为数组
        Calendar c1 = Calendar.getInstance();//获取日历对象
        Date d5 = new Date(0L);
        c1.setTime(d5);//

        int year = c1.get(1);//获取年份1970
        int month = c1.get(2) +1;//获取月份1 (月份表示-1)
        int day = c1.get(Calendar.DAY_OF_MONTH);//获取日数1

        c1.set(Calendar.YEAR,2000);//修改年份为2000
        c1.add(Calendar.MONTH,1);//增加月份



        /*
            JDK8:
                  新增的时间对象都是不可变的，修改对象只会产生新对象
        */
        Set<String> zoneIds = ZoneId.getAvailableZoneIds();//获取所有600个的时区名称
        ZoneId zoneId1 = ZoneId.systemDefault();//Asia/chongqing  获取当前时区名称
        ZoneId zoneId2 = ZoneId.of("Asia/chongqing");//获取指定时区

        Instant now1 = Instant.now();//获取当前时间  世界标准时间
        ZonedDateTime now2 = ZonedDateTime.now();//获取当前时区的时间
        ZonedDateTime time1 =ZonedDateTime.of(2023,12,14,
                19, 40,00,0,ZoneId.of("Asia/chongqing"));//获取指定的时间对象
        ZonedDateTime time2 = time1.withHour(20);//修改年份
        DateTimeFormatter dtfm1 = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss EE a");
        dtfm1.format(time2);//设置格式

        Instant instant1 = Instant.ofEpochSecond(1000L);//根据（秒/毫秒/纳秒）获取Instant对象
        Instant instant2 = Instant.ofEpochSecond(1L);//根据（秒/毫秒/纳秒）获取Instant对象
        Instant instant3 = instant1.minusMillis(1000L);//增加时间系列方法
        Instant instant4 = instant2.minusMillis(1000L);//减少时间系列方法
        boolean result1 = instant3.isBefore(instant4);//true  判断


        LocalDate nowDate = LocalDate.now();//获取当前时间的日历对象
        LocalDate idDate1 = LocalDate.of(2023,12,14);//获取指定时间的日历对象
        int year2 = idDate1.getYear();//获取日历对象的年份
        LocalDate idDate2 = idDate1.withYear(2024);//修改日历对象的年份  同增加减少plus,minus
        Period period = Period.between(idDate1,idDate2);//获取两个时间点的间隔
        ChronoUnit.YEARS.between(idDate1,idDate2);//获取两个时间点的年份差
    }
}
