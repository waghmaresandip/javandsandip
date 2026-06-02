package com.moverloadingmoverriding;

public class Overriding1 extends Overriding {
	void add()
	{
		double salary=600;
		int hours=8;
		 double monthlysalary=salary*8*30;
		 System.out.println("salary is"+monthlysalary);
	}
	public static void main(String[] args)
	{
		Overriding1 o1=new Overriding1();
		o1.add();
	}

	

}
