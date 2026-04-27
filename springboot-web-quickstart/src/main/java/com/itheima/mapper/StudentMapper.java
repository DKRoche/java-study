package com.itheima.mapper;

import com.itheima.pojo.Student;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Select;

import java.util.List;

@Mapper //这个接口是 MyBatis 的映射接口，要帮我生成实现类并交给 IOC 容器管理。
public interface StudentMapper {

    @Select("select * from student")
    List<Student> findAll();//把查询结果封装成 Student 对象列表返回
}