package com.example.componenetscan.annotation;

import com.example.componentscan.Employee;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class appMain1 {
    public static void main(String[] args) {
        ApplicationContext context = new AnnotationConfigApplicationContext("appConfig.class");

        Employee1 employee1 = (Employee1) context.getBean("employee1");
        System.out.println(employee1.toString());
    }
}
