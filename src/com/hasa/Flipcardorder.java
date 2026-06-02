package com.hasa;

public class Flipcardorder {
	void processorder()
	{
		System.out.println("bi");
	}

	public static void main(String[] args)
	{
		Order o1=new Order();
		Flipcardorder []flipcardorder=new Flipcardorder[3];
		Flipcardorder s1=new Flipcardorder();
		Flipcardorder s2=new Flipcardorder();
		Flipcardorder s3=new Flipcardorder();
		flipcardorder[0]=s1;
		flipcardorder[1]=s2;
		flipcardorder[2]=s3;
		o1.f1=flipcardorder;
		o1.makeorder();
		//o1.f1=new Flipcardorder();
		//o1.makeorder();
	}
}
