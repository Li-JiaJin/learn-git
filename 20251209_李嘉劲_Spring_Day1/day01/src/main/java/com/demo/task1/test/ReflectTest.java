package com.demo.task1.test;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import java.io.InputStream;
import java.lang.reflect.Method;

public class ReflectTest {
    public static void main(String[] args) throws Exception {
        DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
        DocumentBuilder builder = factory.newDocumentBuilder();
        InputStream is = ReflectTest.class.getClassLoader().getResourceAsStream("teacher.xml");
        Document doc = builder.parse(is);

        Element root = doc.getDocumentElement();
        String className = root.getElementsByTagName("class").item(0).getTextContent();
        Class<?> teacherClass = Class.forName(className);
        Object teacherObj = teacherClass.newInstance();

        NodeList propertyNodes = root.getElementsByTagName("property");
        for (int i = 0; i < propertyNodes.getLength(); i++) {
            Element property = (Element) propertyNodes.item(i);
            String propName = property.getAttribute("name");
            String propValue = property.getAttribute("value");

            String methodName = "set" + propName.substring(0, 1).toUpperCase() + propName.substring(1);
            Method setterMethod = teacherClass.getDeclaredMethod(methodName, String.class);
            setterMethod.invoke(teacherObj, propValue);
        }


        System.out.println("反射创建的教师对象：" + teacherObj);
    }
}