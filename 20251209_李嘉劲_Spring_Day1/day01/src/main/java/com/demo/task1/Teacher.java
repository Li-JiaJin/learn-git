package com.demo.task1;

public class Teacher {
    private String name;
    private String addr;

    public Teacher() {}

    public void setName(String name) {
        this.name = name;
    }

    public void setAddr(String addr) {
        this.addr = addr;
    }

    @Override
    public String toString() {
        return "Teacher{" +
                "name='" + name + '\'' +
                ", addr='" + addr + '\'' +
                '}';
    }
}