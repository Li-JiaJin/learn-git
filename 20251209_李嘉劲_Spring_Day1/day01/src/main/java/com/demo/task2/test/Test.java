package com.demo.task2.test;

import com.demo.task2.Student;
import com.demo.task2.StudentService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("applicationContext.xml");

        StudentService studentService = (StudentService) context.getBean("studentService");

        Student student = (Student) context.getBean("student");

        studentService.saveStudent(student);
    }
}
