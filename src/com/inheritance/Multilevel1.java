package com.inheritance;

public class Multilevel1  extends Multilevel{

	int followers;
	int following;
	int post;
	Multilevel1(int id,String name,float marks,int followers,int following,int post)
	{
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
}
