package com.itheima;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;

/*
    自动封装：springboot组件自动扫描Bean对象 的范围只能够在当前模块
@ComponentScan({"com.itheima"})     方法一：该注解指定其他模块
@Import({bean.class})               方法二：
@EnableXXX                          方法三：直接导入 第三方自己封装好的注解
*/

@SpringBootApplication
public class SpringbootWebQuickstartApplication {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootWebQuickstartApplication.class, args);
    }

}
