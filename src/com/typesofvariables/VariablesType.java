package com.typesofvariables;

public class VariablesType {
	int id;
	String name;
	static double salary=200;
	float marks;
	public VariablesType(int id, String name, float marks) {
		super();
		this.id = id;
		this.name = name;
		
		this.marks = marks;
	}
	/*static double getsalary()
	{
		int hours=8;
		salary=(salary*hours)*30;
		return salary;
	}*/
	 void display()
	{
		System.out.println("id is"+id);
		System.out.println("name is"+name);
		//System.out.println("salary is"+getsalary());
		System.out.println("salary is"+salary);
		System.out.println("marks is"+marks);
	}
	public static void main(String[] args)
	{
		VariablesType vs=new VariablesType(10,"hero",30.30f);
		vs.display();
		VariablesType vs1=new VariablesType(11,"nero",30.30f);
		vs1.display();
	}
	}
	



