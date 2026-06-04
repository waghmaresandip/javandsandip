package com.exception;

import java.util.Scanner;
import java.util.InputMismatchException;
public class ExceptionHandling {
	//public static void main(String[] args)
	//{
		//try
	//	{
		//	Scanner sc=new Scanner(System.in);
			//System.out.println(10/0);
			/*int numbers[]= {10,20,30,40,50};
			System.out.println(numbers[10]);*/
			/*int []numbers= {10,20,30,40};
			System.out.println(numbers[-10]);*/
			/*String str="null";
			System.out.println(str.toUpperCase());*/
			/*System.out.println("enter the integer");
			int age=sc.nextInt();
			System.out.println(age);
			
	}
	catch(ArithmeticException e)
	{
		System.out.println(e.getMessage());
	}
		catch(ArrayIndexOutOfBoundsException s)
		{
			System.out.println(s.getMessage());
		}
		catch(NegativeArraySizeException k)
		{
			System.out.println(k.getMessage());
		}
		catch(NullPointerException l)
		{
			l.printStackTrace();
		}
		catch(InputMismatchException m)
		{
			System.out.println("enter integers only");
		}*/
/*	void bank()
	{
		Scanner sc=new Scanner(System.in);
		int balance=2000;
		System.out.println("enter amout to be withdraw");
		int amount=sc.nextInt();
		if(amount<0)
		{
			throw new InvalidAmountException("invalid amount");
		}
		else
		{
			if(amount<=balance)
			{
				System.out.println("balannce is"+(balance-amount));
			}
			else
			{
				throw new InsufficientFundsException("insufficient funds");
			}
		}
	}
	public static void main(String[] args)
	{
		ExceptionHandling ex=new ExceptionHandling();
		try
		{
		ex.bank();
		}
		catch(InvalidAmountException e)
		{
			System.out.println(e.getMessage());
		}
		catch(InsufficientFundsException u)
		{
			System.out.println(u.getMessage());
		}
	}*/
	static void Throws() throws ArithmeticException
	{
		System.out.println(10/2);
	}
	public static void main(String[] args)
	{
		try
		{
		Throws();
		}
		catch(ArithmeticException m)
		{
			System.out.println(m.getMessage());
		}
	}

	

}
