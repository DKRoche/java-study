package com.itheima.controller;

import com.itheima.pojo.User;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.web.bind.annotation.*;

import java.util.List;


/*
测试请求参数接取
*/
@RestController //将方法返回值直接相应，或转为json格式响应
public class RequsetController {

    // 1.简单参数
    // 原始方式
//    @RequestMapping("/simpleParam")
//    public String simpleParam(HttpServletRequest request) {
//        //获取请求参数
//        String name = request.getParameter("name");
//        String ageStr = request.getParameter("age");
//
//        int ageInt = Integer.parseInt(ageStr);//原始方法需要手动转换类型
//        System.out.println(name + " " + ageInt);
//        return "success";
//
//    }


    // springboot方式
    @RequestMapping("/simpleParam")
    public String simpleParam(@RequestParam(name="name", required = false)String username, Integer age) {
        System.out.println(username + " " + age);//post测试的参数name不对应的话，输出null；可用注解映射，但用了注解默认require为true,就必须传递这个参数
        return "success";
    }



    // 2.实体参数，封装了pojo.User对象
    @RequestMapping("/complexPojo")
    public String complexPojo(User user) {
        System.out.println(user);
        return "success";
    }


    //json参数，加注解，声明参数是从body里的json格式来的
    @RequestMapping("/jsonParam")
    public String jsonParam(@RequestBody User user) {
        System.out.println(user);
        return "success";
    }


    //数组集合参数，加注解，把请求参数明确绑定到方法参数上
    @RequestMapping("/listParam")
    public String listParam(@RequestParam List<String> hobby) {
        System.out.println(hobby);
        return "success";
    }


    //路径参数，加注解，参数来自URL路径中的占位符 {id}
    @RequestMapping("/path/{id}")
    public String PathParam(@PathVariable Integer id) {
        System.out.println(id);
        return "success";
    }

}
