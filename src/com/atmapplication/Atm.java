package com.atmapplication;

import java.util.Scanner;

public class Atm {

	public static void main(String[] args)
	{
		int choice=0;
		int balance=1000;
		int attempts=0;
		int pin=1212;
		int userpin;
		Scanner sc=new Scanner(System.in);
		while(attempts<3)
		{
			System.out.println("enter the pin");
			userpin=sc.nextInt();
			if(pin==userpin)
			{
				
				while(choice!=4)
				{
					System.out.println("atm alpplication");
					System.out.println("1. check balance");
					System.out.println("2.deposite");
					System.out.println("3. withdraw");
					System.out.println("4.exit");
					
					System.out.println("enter your choice");
					choice=sc.nextInt();
				if(choice==1)
				{
					System.out.println("your balance is"+balance);
				}
				if(choice==2)
				{
					System.out.println("enter amount of diposite");
					int amount=sc.nextInt();
					if(amount<0)
					{
						System.out.println("invalid amount");
					}
					else
					{
						balance=balance-amount;
						System.out.println("balance is"+balance);
						
					}
				}
				if(choice==3)
				{
					System.out.println("enter amount of withdraw");
					int withdraw=sc.nextInt();
					if(withdraw>0&&withdraw<=balance)
					{
						System.out.println("the balance is"+(balance-withdraw));
					}
					else
					{
						System.out.println("invalid amount or insufficient funds");
					}
				}
				if(choice==4)
				{
					System.out.println("thank you");
				}
			}
				break;
			}
			else
			{
				attempts++;
				System.out.println("attempts left"+(3-attempts));
				if(attempts==3)
				{
					System.out.println("account blocked to many attempts");
				}
			}
		}
	}

}
