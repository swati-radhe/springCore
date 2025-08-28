package com.springcore.spel;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Demo {

//	@Value("#{3*4}")

	@Value("#{3>4 ? 3 : 4}")
	private int x;
	
//	@Value("#{demo.x+4}")

	@Value("#{T(java.lang.Math).sqrt(25)}")
	private int y;
	
	@Value("#{T(com.springcore.spel.Demo).SayHello()}")
	private String z;
	
	@Value("#{ new java.lang.String('hihi')}")
	private String name;
	
	@Value("#{ 8>3 }")
	private Boolean isActive;
	
	public int getX() {
		System.out.println("get");
		return x;
	}
	public void setX(int x) {
		this.x = x;
	}
	public int getY() {
		return y;
	}
	public void setY(int y) {
		this.y = y;
	}
	
	public String getZ() {
		return z;
	}
	public void setZ(String z) {
		this.z = z;
	}
	
	public String getName() {
		return name;
	}
	public void setName(String name) {
		this.name = name;
	}
	
	
	public Boolean getIsActive() {
		return isActive;
	}
	public void setIsActive(Boolean isActive) {
		this.isActive = isActive;
	}
	
	@Override
	public String toString() {
		return "Demo [x=" + x + ", y=" + y + ", z=" + z + ", name=" + name + ", isActive=" + isActive + "]";
	}
	public static String SayHello() {
		return "hello Swati" ;
	}
}
