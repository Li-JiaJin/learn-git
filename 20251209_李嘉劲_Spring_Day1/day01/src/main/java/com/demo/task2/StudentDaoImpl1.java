package com.demo.task2;

public class StudentDaoImpl1 implements StudentDao {
    @Override
    public void save(Student student) {
        System.out.println("【实现类1】保存学生：" + student);
    }
}