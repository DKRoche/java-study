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
    mapper.StudentMapper专门负责访问 student表
*/
@SpringBootTest //把整个 Spring Boot 环境启动起来，这样 @Autowired 才能生效
class SpringbootMybatisQuickStartApplicationTest {

    //自动从 Spring Ioc 容器里找一个合适的对象
    @Autowired
    private StudentMapper studentMapper;


    //表示这是测试方法
    @Test
    public void listStudent(){
        List<Student> studentList = studentMapper.findAll();
        studentList.stream().forEach(System.out::println);
    }
/*
    @Test
    public void getStudent(){
        Student studnet = studentMapper.getStudentById_1(1);
        System.out.println(studnet);
    }*/

    @Test
    public void delete(){
        studentMapper.delete(6);
    }

    @Test
    public void insert(){
        //构造学生对象
        Student student = new Student();
        student.setName("小黄");
        student.setMajor("英语");
        student.setScore(80);

        studentMapper.insert(student);
        System.out.println(student.getId());
    }

    @Test
    public void update(){
        //构造学生对象
        Student student = new Student();
        student.setId(7);   //更改id为7的对象
        student.setScore(60);

        studentMapper.update(student);
    }

}
