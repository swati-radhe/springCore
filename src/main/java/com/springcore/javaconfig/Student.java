package com.springcore.javaconfig;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Student {
   
	@Value("#{9}")
	private int x;

   public int getX() {
	return x;
   }

   public void setX(int x) {
	this.x = x;
   }

   @Override
   public String toString() {
	return "Student [x=" + x + "]";
   }
   
}
