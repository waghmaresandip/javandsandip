package com.inheritance;

public class A {
	int id;
	String name;
	double marks;
	A()
	{
		
	}
	A(int id,String name,double marks)
	{
		//System.out.println("A class constructer");
		super();
		this.id=id;
		this.name=name;
		this.marks=marks;
	}
	void display()
	{
		System.out.println("id is"+id);
		System.out.println("name is"+name);
		System.out.println("marks are"+marks);
	}

	
}
