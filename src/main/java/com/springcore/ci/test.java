package com.springcore.ci;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("check-1");
	   ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/ci/ciconfig.xml");
		System.out.println("check-2");
      Person person = (Person) context.getBean("person");
      Addition add = (Addition) context.getBean("add");
      add.doSum();
	   System.out.println(person);
	}

}
