package com.constructer;

public class Const {
  /* int empid;
   String empname;
   double salary;
   String dept;
	public Const(int empid,String empname,double salary,String dept)
	{
		super();
		this.empid=empid;
		this.empname=empname;
		this.salary=salary;
		this.dept=dept;
		display();
	}
	void display()
	{
		System.out.println("employee id is"+empid);
		System.out.println("employee name is"+empname);
		System.out.println("employee salary"+salary);
		System.out.println("employee dept is"+dept);
	}
	public static void main(String[] args)
	{
		new Const(1,"rasjis",2000,"hr");
		
	}*/
	
	/*Const()
	{
		this(10);
		System.out.println("why");
	}
	Const(int a)
	{
		this(10,20);
		System.out.println("hi");
	}
	Const(int a,int b)
	{
		System.out.println("bi");
	}
	public static void main(String[] args)
	{
		Const c1=new Const();
	}*/
	int i=1;
	void add()
	{
		add1();
		add2();
		for(;i<10;)
		{
			i++;
		add();
		
		}
	}
	void add1()
	{
		System.out.println("java");
	}
	void add2()
	{
		System.out.println("c++");
	}
	public static void main(String[] args)
	{
		Const m1= new Const();
		m1.add();
	}
}
