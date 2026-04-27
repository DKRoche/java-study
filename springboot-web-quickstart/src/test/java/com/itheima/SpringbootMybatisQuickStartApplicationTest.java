package com.itheima;

import com.itheima.mapper.StudentMapper;
import com.itheima.pojo.Student;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.test.context.SpringBootTest;

import java.util.List;


/*
application.properties连接数据库
    pojo.Student把sql_tutorial.student表格的每行数据，变成一个java对象
    mapper.StudentMapper专门负责访问 student 表
*/
@SpringBootTest //把整个 Spring Boot 环境启动起来，这样 @Autowired 才能生效
class SpringbootMybatisQuickStartApplicationTest {

    @Autowired  //自动把 StudentMapper 注入进来
    private StudentMapper studentMapper;

    @Test   //表示这是测试方法
    public void testListStudent(){
        List<Student> studentList = studentMapper.findAll();
        studentList.stream().forEach(System.out::println);

    }
}
