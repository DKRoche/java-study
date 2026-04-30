package com.itheima.pojo;

import lombok.*;

//简化下面构造方法
/*
@Setter
@Getter
@ToString
@EqualsAndHashCode*/

@Data
@NoArgsConstructor
@AllArgsConstructor
public class Student {
    private Integer id;
    private String name;
    private String major;
    private Integer score;


/*
    public Student() {

    }

    public Student(Integer id, String name, String major, Integer score) {
        this.id = id;
        this.name = name;
        this.major = major;
        this.score = score;
    }


    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getMajor() {
        return major;
    }

    public void setMajor(String major) {
        this.major = major;
    }

    public Integer getScore() {
        return score;
    }

    public void setScore(Integer score) {
        this.score = score;
    }


    @Override
    public String toString() {
        return "Student{" +
                "id=" + id +
                ", name='" + name + '\'' +
                ", major='" + major + '\'' +
                ", score=" + score +
                '}';
    }*/
}