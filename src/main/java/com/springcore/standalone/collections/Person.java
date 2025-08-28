package com.springcore.standalone.collections;

import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;

public class Person {
   private List<String> friends;
   private Set<Integer> number;
   private Map<String,Integer> FeeCourse;
   private Properties properties;
   
   public List<String> getFriends() {
	return friends;
   }

   public void setFriends(List<String> friends) {
	this.friends = friends;
   }

   public Map<String,Integer> getFeeCourse() {
	return FeeCourse;
   }

   public void setFeeCourse(Map<String,Integer> feeCourse) {
	FeeCourse = feeCourse;
   }


   public Set<Integer> getNumber() {
	return number;
   }

   public void setNumber(Set<Integer> number) {
	this.number = number;
   }

   @Override
   public String toString() {
	return "Person [friends=" + friends + ", number=" + number + ", FeeCourse=" + FeeCourse + "]";
   }

   public Properties getProperties() {
	return properties;
   }

   public void setProperties(Properties properties) {
	this.properties = properties;
   }
   
   
}
