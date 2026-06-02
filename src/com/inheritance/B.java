package com.inheritance;

public class B extends A{
int id;
	int followers;
	int following;
	int post;
	B()
	{
		
	}
	B(int id,String name,double marks,int followers,int following,int post)
	{
		//System.out.println("B class consructer");
		super(id,name,marks);
		this.followers=followers;
		this.following=following;
		this.post=post;
		display1();
	}
	void display1()
	{
		display();
		System.out.println("followers are"+followers);
		System.out.println("following are"+following);
		System.out.println("post are"+post);
	}
	void  add()
	{
		/*System.out.println(this.id);
		System.out.println(super.id);
		super.display();
		this .display1();*/
		new B(10,"sagar",90.90,2000,3000,45);
		//b.id=101;
		//b.name="sagar";
		//b.marks=90.90;
		//b.followers=1010;
		//b.following=2020;
		//b.post=202;
		/*System.out.println(b.id);
		System.out.println(b.name);
		System.out.println(b.marks);
		System.out.println(b.followers);
		System.out.println(b.post);*/
		//b.display();
		//b.display1();
	}
	public static void main(String[] args)
	{
		B n=new B();
		n.add();
	}

}
