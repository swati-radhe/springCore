package com.springcore.lifecycle;

import org.springframework.context.support.AbstractApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Test {

	public static void main(String[] args) {
     // AbstractApplicationContext is parent class of ApplicationContext and Having method to call destroy method.
		AbstractApplicationContext context = new ClassPathXmlApplicationContext("com/springcore/lifecycle/config.xml");
	Price price = (Price) context.getBean("price");
	System.out.println(price);
//	To Call Destroy method
	context.registerShutdownHook();
	Rate rate = (Rate) context.getBean("rate");
	System.out.println(rate);
	Charge charge = (Charge) context.getBean("charge");
	System.out.println(charge);

	}

}
