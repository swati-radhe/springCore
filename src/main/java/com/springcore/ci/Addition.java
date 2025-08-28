package com.springcore.ci;

public class Addition {
   private int x;
   private int y;
   
   public Addition(double x, double y) {
	   System.out.println("double");
	   this.x = (int) x;
	   this.y = (int) y;
   }
   
   public Addition(int x, int y) {
	  System.out.println("int");
	  this.x = x;
	  this.y = y;
   }
  
   public Addition(String x, String y) {
	   System.out.println("String");
	   this.x = Integer.parseInt(x);
	   this.y = Integer.parseInt(y);
   }
   
   public void doSum() {
	   System.out.println("x is =" + this.x);
	   System.out.println("y is =" + this.y);

	   System.out.println("addition is =" + (this.x+this.y));
   }
   
}
