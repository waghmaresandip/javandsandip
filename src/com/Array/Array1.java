package com.Array;

import java.util.Scanner;

public class Array1 {
	public static void main(String[] args)
	{

	/*int[] numbers=new int[3];
	numbers[0]=10;
	numbers[1]=20;
	numbers[2]=30;
	System.out.println(numbers[0]);
	System.out.println(numbers[1]);
	System.out.println(numbers[2]);
	}*/
		/*Scanner sc=new Scanner(System.in);
		System.out. println("enter size for array");
		int size=sc.nextInt();
	int []numbers=new int[size];
	System.out.println("enter array elements");
	for(int i=0;i<size;i++)
	{
		System.out.println("enter array value for index"+i);
		numbers[i]=sc.nextInt();
	}
	for(int i=0;i<size;i++)
	{
		System.out.println("the value for index"+i+"is"+numbers[i]);
	}*/
		/*Scanner sc=new Scanner(System.in);
		System.out.println("enter size for array");
		int size=sc.nextInt();
		byte []numbers=new byte[size];
		for(int i=0;i<size;i++)
		{
			
			System.out.println(" the value for index"+i);
			numbers[i]=sc.nextByte();
			
		}
		for(int i=0;i<size;i++)
		{
			System.out.println("the value for index"+i+"is"+numbers[i]);
		}*/
		/*Scanner sc=new Scanner(System.in);
		System.out.println("enter size for array");
		int size=sc.nextInt();
		short []numbers=new short[size];
		for(int i=0;i<size;i++)
		{
			System.out.println("enter the value for index is"+i);
			numbers[i]=sc.nextShort();
		}
		for(int i=0;i<size;i++)
		{
			System.out.println("the index position"+i+"and valuue is"+numbers[i]);
		}*/
		/*Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of array");
		int size=sc.nextInt();
		long []numbers=new long[3];
		
		
		for(int i=0;i<size;i++)
		{
			System.out.println("the valuse for index position"+i);
			numbers[i]=sc.nextLong();
			
		}
		for(int i=0;i<size;i++)
		{
			System.out.println("the value for index"+i+"is"+numbers[i]);
		}*/
		/*Scanner sc=new Scanner(System.in);
		System.out.println("enter the size for array");
		int size=sc.nextInt();
		double []numbers=new double[size];
		for(int i=0;i<size;i++)
		{
			System.out.println("enter the index position for value "+i);
			numbers[i]=sc.nextDouble();
		}
		for(int i=0;i<size;i++)
		{
			System.out.println("the index postion is"+i+"and value is"+numbers[i]);
		}*/
		/*Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of array");
		int size=sc.nextInt();
		float []numbers=new float[3];
		for(int i=0;i<size;i++)
		{
			System.out.println("enter the index position"+i);
			numbers[i]=sc.nextFloat();
		}
		for(int i=0;i<size;i++)
		{
			System.out.println("the index position is"+i+"value is"+numbers[i]);
		}
		*/
	/*Scanner sc=new Scanner(System.in);
	System.out.println("enter the size of array");
	int size=sc.nextInt();
	boolean []numbers=new boolean[size];
	for(int i=0;i<size;i++)
	{
		System.out.println("enter the index postion for values"+i);
		numbers[i]=sc.nextBoolean();
	}
	for(int i=0;i<size;i++)
	{
		System.out.println("the value for index position "+i+"and the value is"+numbers[i]);
	}
	*/
		/*Scanner sc=new Scanner(System.in);
		System.out.println("enter the size for array");
		int size=sc.nextInt();
		char []numbers=new char[size];
		for(int i=0;i<size;i++)
		{
			System.out.println("enter the value for index position is"+i);
			numbers[i]=sc.next().charAt(0);
		}
		for(int i=0;i<size;i++)
		{
			System.out.println("the index number is"+i+"and the value is"+numbers[i]);
		}*/
		/*Scanner sc=new Scanner(System.in);
		System.out.println("enter the size of array");
		int size=sc.nextInt();
		String [] numbers=new String[size];
		for(int i=0;i<size;i++)
		{
			System.out.println("enter the value for index position is"+i);
			numbers[i]=sc.next();
		}
		for(int i=0;i<size;i++)
		{
			System.out.println("the indexposition is"+i+"value is"+numbers[i]);
		}*/
		Employee []employee=new Employee[3];
		Employee e1=new Employee(10,"sagar",34.45);
		Employee e2=new Employee(20,"sunil",56.67);
		Employee e3=new Employee(30,"sachin",78.89);
		employee[0]
=e1;
		employee[1]=e2;
		employee[2]=e3;
		for( int i=0;i<3;i++)
		{
			System.out.println(employee[i]);
		}
}
}