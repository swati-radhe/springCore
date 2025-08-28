package com.springcore.lifecycle;

public class Price {
  private double price;

  public double getPrice() {
	return price;
  }

  public void setPrice(double price) {
	  System.out.println("inside setter.");
	this.price = price;
  }
  
  @Override
  public String toString() {
  	return "Price [price=" + price + "]";
  }
  
//  ye int return krne pr bhi chlega kyuki spring return type ko ignore krega vo bss check krega method exist krta h agr ka to chlne do .
//  public int init() {
//	  System.out.println("inside init.");
//	  return 1;
//  }

  public void init() {
	  System.out.println("inside init.");
  }
  public void end() {
	  System.out.println("inside destroy.");
  }
}
