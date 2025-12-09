package com.demo.task2;

public class StudentDaoImpl2 implements StudentDao {
    @Override
    public void save(Student student) {
        System.out.println("【实现类2】保存学生：" + student);
    }
}