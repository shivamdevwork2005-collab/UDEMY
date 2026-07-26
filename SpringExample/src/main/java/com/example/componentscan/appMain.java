package com.example.componentscan;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class appMain {
    public static void main(String[] args) {
        ApplicationContext context = new ClassPathXmlApplicationContext("componenetScanDemo.xml");

        Employee employee = (Employee) context.getBean("employee");
        System.out.println(employee.toString());
    }
}
