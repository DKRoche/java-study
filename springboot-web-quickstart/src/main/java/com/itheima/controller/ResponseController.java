package com.itheima.controller;


import com.itheima.pojo.Result;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


/*
请求处理类，运行后占用8080端口，浏览器搜索http://localhost:8080/hello
*/
@RestController     //将方法返回值直接相应，或转为json格式响应
public class ResponseController {
/*    @RequestMapping("/hello")
    public String hello(){
        System.out.println("Hello World~!");
        return "Hello World~~~";
    }*/


    //响应封装到result类
    @RequestMapping("/hello")
    public Result hello(){
        System.out.println("Hello World!");
        //return new Result(1,"succes","Hello World~!");
        return Result.success("Hello World~");
    }
}
