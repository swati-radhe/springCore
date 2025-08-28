package com.springcore.stereotype;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
      ApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/stereotype/config.xml");
//      Person person =context.getBean("obj",Person.class);
//      System.out.println(person.hashCode());

//      System.out.println(person);
//      System.out.println("_______________________________________");
//      System.out.println(person.getAddress());
      
//      Person person1 =context.getBean("obj",Person.class);
//      System.out.println(person1.hashCode());
      
      Teacher t =context.getBean("t1",Teacher.class);
      System.out.println(t.hashCode());    
      Teacher t1 =context.getBean("t1",Teacher.class);
      System.out.println(t1.hashCode());
	}

}
