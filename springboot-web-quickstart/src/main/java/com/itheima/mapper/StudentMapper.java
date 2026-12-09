package com.itheima.mapper;

import com.itheima.pojo.Student;
import org.apache.ibatis.annotations.*;

import java.util.List;

@Mapper //自动生成这个专门访问数据库的接口的实现类bean，并交给 SpringIoc 容器
public interface StudentMapper {

    //查询数据
    //   根据id查询员工，数据库字段名 和 Student类的属性名不一致时，不会自动封装
    @Select("select * from student")
    List<Student> findAll();//把查询结果封装成 Student 对象列表返回
/*
    //方法一：起别名
    @Select(value = "select id, name, major major, score score " +
            "from student where id = #{id}")
    public Student getStudentById_1(Integer id);

    //方法二：手动映射封装
    @Results({
            @Result(column = "major", property = "major"),
            @Result(column = "score", property = "score")
    })
    @Select("select * from student")
    public Student getStudentById_2(Integer id);

    //方法三：开启mybatis的驼峰命名自动映射开关*/


    //删除数据
    //   预编译sql：性能更高（缓存），更安全（防止sql注入）
    @Delete("delete from student where id = #{id}")
    public void delete(Integer id);


    //插入数据，也可以用实体类封装起来
    //   返回主键值
    @Options(useGeneratedKeys = true, keyProperty = "id")
    @Insert("INSERT INTO student " +
            "VALUES(#{id}, #{name}, #{major}, #{score})")
    public void insert(Student student);


    //更新数据
    @Update("UPDATE student " +
            "SET score = #{score} " +
            "WHERE id = #{id}")
    public void update(Student student);
}