package com.xzit.test;

import com.xzit.model.Teacher;
import com.xzit.util.SessionUtil;
import org.apache.ibatis.io.Resources;
import org.apache.ibatis.session.SqlSession;
import org.apache.ibatis.session.SqlSessionFactory;
import org.apache.ibatis.session.SqlSessionFactoryBuilder;

import java.io.IOException;
import java.io.InputStream;
import java.util.List;

public class TextQuery {
    public static void main(String[] args) throws IOException {
        Teacher teacher = new Teacher();
        SqlSession session = SessionUtil.getSession(true);
//        List<Teacher> list = session.selectList("selectList");
//        list.forEach(System.out::println);
//        session.update("updateObject",teacher);
//        session.update("updateObject",teacher);
        session.delete("deleteObject", teacher);
        session.close();


    }
}
