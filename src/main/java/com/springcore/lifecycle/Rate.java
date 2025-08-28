package com.springcore.lifecycle;

import org.springframework.beans.factory.DisposableBean;
import org.springframework.beans.factory.InitializingBean;

public class Rate implements InitializingBean , DisposableBean {
   private double rate;

   public double getRate() {
	return rate;
   }

   public void setRate(double rate) {
	this.rate = rate;
   }

   @Override
   public String toString() {
	return "Rate [rate=" + rate + "]";
   }

   @Override
   public void afterPropertiesSet() throws Exception {
	// TODO Auto-generated method stub
	System.out.println("inside afterPropertiesSet");
   }
   
   @Override
   public void destroy() throws Exception {
	   // TODO Auto-generated method stub
		System.out.println("inside afterPropertiesSet destroy");
   }
   
}
