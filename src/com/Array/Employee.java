package com.Array;

public class Employee {
  int id; 
  String name;
   double marks;
   public Employee(int id, String name, double marks) {
	super();
	this.id = id;
	this.name = name;
	this.marks = marks;
   }
   @Override
   public String toString() {
	return "Employee [id=" + id + ", name=" + name + ", marks=" + marks + "]";
   }
   
 
	
}
