package com.itheima.z_others;

import java.io.IOException;
import static java.lang.Runtime.*;
public class RuntimeDemo {
    public static void main(String[] args) throws IOException {
/*
        public static   Runtime.getRuntime()    当前系统的运行环境对象
        public void     exit(int status)        停止虚拟机
        public int      availableProcessors()   获得cpu的线程数
        public long     maxMemory()             JVM能从系统中获取总内存的大小(byte)
        public long     totalMemory()           JVM已经从系统中获取的内存大小(byte)
        public long     freeMemory()            JVM剩余内存大小(byte)
        public Process  exec(String command)    运行cmd命令
*/

        System.out.println(getRuntime().availableProcessors());//8
        System.out.println(getRuntime().maxMemory());//4236247040 byte == 4 GB
        Runtime.getRuntime().exec("notepad");//shutdown: 关机     -s: 默认在1分钟后关机
                                                      //                   -s -t； 指定关机时间    -a: 取消关机    -r: 重启
        getRuntime().exit(0);
    }
}
