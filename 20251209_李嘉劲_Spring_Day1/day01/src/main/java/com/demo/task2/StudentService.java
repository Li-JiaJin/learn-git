package com.demo.task2;

public class StudentService {
    private StudentDao studentDao;

    public void setStudentDao(StudentDao studentDao) {
        this.studentDao = studentDao;
    }

    public void saveStudent(Student student) {
        System.out.println("StudentService：开始处理保存学生业务...");
        studentDao.save(student);
    }
}
