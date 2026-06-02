package com.methods;

public class MethodR {

	/*int add(int a,int b)
	{
		return (a+b);
	}
	float add1(int a,int b)
	{
		return 20.20f;
	}
	double add2(String m1,String m2)
	{
		return 20.20;
	}
	byte add3(int a,int b)
	{
		return 125;
	}
	short add4(int a,int b)
	{
		return 3456;
	}
	long add5(double a,double b)
	{
		return 123456789012345l;
	}
	boolean add6(char a,char b)
	{
		return true;
	}
	char add7(float a,float b)
	{
		return 'M';
	}
	String as(int a,char c)
	{
		return "raje";
	}
	public static void main(String[] args)
	{
		MethodR m1=new MethodR();
		int add1=m1.add(12,20);
		System.out.println(add1);
		float f=m1.add1(10, 201);
		System.out.println(f);
		double d=m1.add2("rahul", "nargise");
		System.out.println(d);
		byte b=m1.add3(12,34);
		System.out.println(b);
		short s=m1.add4(12, 67);
		System.out.println(s);
		long l=m1.add5(20.20,30.30);
		System.out.println(l);
		boolean b1=m1.add6('a','b');
		System.out.println(b1);	
		char v=m1.add7(20.20f,30.30f);
		System.out.println(v);
		String s1=m1.as(20, 'n');	
		System.out.println(s1);
				
		
	}*/
	int id;
	String name;
	long password;
	float marks9;
	MethodR(int id,String name,long password,float marks9)
	{
		super();
		this.id=id;
		this.name=name;
		this.password=password;
		this.marks9=marks9;
		display();
	}
	void display()
	{
		System.out.println("id is"+id);
		System.out.println("name is"+name);
		System.out.println("password is"+password);
		System.out.println("marks are"+marks9);
		System.out.println("----------");
	}
	public static void main(String[] args)
	{
		new MethodR(10,"wqghmare",1234567890123456l,90.90f);
		new MethodR(20,"saidhu",234567890123456l,30.40f);
		/*System.out.println(m1.id);
		System.out.println(m1.name);
		System.out.println(m1.password);
		System.out.println(m1.marks9);*/
	}

}


