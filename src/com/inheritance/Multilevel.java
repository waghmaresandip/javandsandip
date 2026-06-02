package com.inheritance;

public class Multilevel {

	int id;
	String name;
	float marks;
	Multilevel(int id,String name,float marks)
	{
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	
		
	
	void display()
	{
		System.out.println("id is"+id);
		System.out.println("name is"+ name);
		System.out.println("marks are"+marks);
	}
}
