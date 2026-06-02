package com.inheritance;

public class Multilevel2 extends Multilevel1 {
	String status;
	int wnumber;
	int pendingRequest;
	Multilevel2(int id,String name,float marks,int followers,int following,int post,String status,int wnumber,int pendingRequest)
	{
		super(id,name,marks,followers,following,post);
		this.status=status;
		this.wnumber=wnumber;
		this.pendingRequest=pendingRequest;
		display2();
	}
	void display2()
	{
		System.out.println("status is"+status);
		System.out.println("wnumber is"+wnumber);
		System.out.println("pendingRequest is"+pendingRequest);
	}

public static void main(String[] args)
{
	new Multilevel1(10,"sachin",70.70f,2000,3000,60);
	//m1.followers=102;
	//m1.following=2000;
	//m1.post=90;
	//m1.id=101;
	//m1.name="satisgh";
	//m1.marks=70.70f;
	/*System.out.println("id is"+m1.id);
	System.out.println("name is"+m1.name);
	System.out.println("marks are"+m1.marks);
	System.out.println("followers are"+m1.followers);
	System.out.println("followings are"+m1.following);
	System.out.println("post are"+m1.post);*/
	//m1.display();
	//m1.display1();
	
	new Multilevel2(20,"saurav",90.90f,4000,5000,500,"iam sandip",12345678,500);
	//m2.id=102;
	//m2.name="sarika";
	//m2.marks=80.80f;
	//m2.followers=2000;
	//m2.following=3000;
	//m2.post=90;
	//m2.status="i am here";
	//m2.wnumber=30;
	//m2.pendingRequest=90;
	/*System.out.println("id is"+m2.id);
	System.out.println("name is"+m2.name);
	System.out.println("marks are"+m2.marks);
	System.out.println("followers are"+m2.followers);
	System.out.println("followings are"+m2.following);
	System.out.println("post are"+m2.post);
	System.out.println("status is"+m2.status);
	System.out.println("wnumber is"+m2.wnumber);
	System.out.println("pending request is"+m2.pendingRequest);*/
	//m2.display();
	//m2.display1();
	//m2.display2();
			
	
}
}
