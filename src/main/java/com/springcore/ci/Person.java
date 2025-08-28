package com.springcore.ci;

import java.util.List;

public class Person {
   private String name;
   private int id;
   private Certificate certi;
   private List<String> phones;
   
   public Person(String name, int id, Certificate certi , List<String> phones) {
	super();
	System.out.println("Ssadas");
	this.name = name;
	this.id = id;
	this.certi = certi;
	this.phones =phones;
   }

   @Override
   public String toString() {
	// TODO Auto-generated method stub
		System.out.println("Ssada-s");
    return "name "+ this.name +  " id "+ this.id + " { certi " + this.certi.name +"} " + " list of phones " + this.phones;
   }
   
   
}
