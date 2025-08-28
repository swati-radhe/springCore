package com.springcore.ci;

public class Certificate {
    String name;

   public Certificate(String name) {
	super();
	   System.out.println("checl---");
this.name = name;
   }

   @Override
   public String toString() {
	// TODO Auto-generated method stub
	   System.out.println("checl");
	return this.name;
   }
   
   
}
