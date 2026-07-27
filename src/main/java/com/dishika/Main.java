package com.dishika;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {
    public static void main(String[] args) {
        // System.out.println("Hello world!");
        // Dev obj = new Dev();
        // obj.build();

        ApplicationContext context = new ClassPathXmlApplicationContext("spring.xml");

        // Dev obj = (Dev) context.getBean("dev");
        // obj.build();

        Dev obj = (Dev) context.getBean("dev");
        // obj.setAge(22);
        // System.out.println(obj.getAge());   
        obj.build();    
    }
}