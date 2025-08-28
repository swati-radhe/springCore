package com.springcore.standalone.collections;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        ApplicationContext cont = new ClassPathXmlApplicationContext("com/springcore/standalone/collections/config.xml");
        Person person = (Person) cont.getBean("person");
        System.out.println(person);
        System.out.println(person.getFriends().getClass().getName());
        System.out.println("-----------------------------------------------------");
        System.out.println(person.getFeeCourse().getClass().getName());
        System.out.println("-----------------------------------------------------");
        System.out.println(person.getNumber().getClass().getName());
        System.out.println("-----------------------------------------------------");
        System.out.println(person.getProperties());

	}

}
