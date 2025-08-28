package com.springcore.ref;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class testref {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/ref/refconfig.xml");
//		B b = (B) context.getBean("bref");
//		System.out.println(b.getY());
		
		A a = (A) context.getBean("aref");
		System.out.println(a);
		System.out.println(a.getX());
		System.out.println(a.getOb());

	}

}
