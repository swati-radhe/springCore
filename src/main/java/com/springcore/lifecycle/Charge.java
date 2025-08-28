package com.springcore.lifecycle;

import javax.annotation.PostConstruct;
import javax.annotation.PreDestroy;

public class Charge {
  private String type;

  public String getType() {
	return type;
  }

  public void setType(String type) {
	this.type = type;
  }

  @Override
  public String toString() {
	return "Charge [type=" + type + "]";
  }
  
  @PostConstruct
  public void start() {
	  System.out.println("inside start");
  }
  
  @PreDestroy
  public void end() {
	  System.out.println("inside end ?");
  }
}


