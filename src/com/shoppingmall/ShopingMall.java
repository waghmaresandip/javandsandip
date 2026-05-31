package com.shoppingmall;

import java.util.Scanner;

public class ShopingMall {
	public static void main(String[] args)
	{
		int choice=0;
		int subchoice=0;
		int balance=50000;
		Scanner sc=new Scanner(System.in);
		
		do
		{
			System.out.println("shopping mall");
			System.out.println("1.electronics");
			System.out.println("2.cloths");
			System.out.println("3.exit");
			System.out.println("enter your choice");
			choice=sc.nextInt();
			if(choice==1)
			{
				do
				{
					System.out.println("1.headphone(500)");
					System.out.println("2.powerbank(90000)");
					System.out.println("3.charger(2000");
					System.out.println("4. back to main menu");
					System.out.println("enter your choice");
					subchoice=sc.nextInt();
					if(subchoice==1&& balance>=500)
					{
						balance=balance-500;
						System.out.println("balance is"+balance);
					}
					else if(subchoice==2&& balance>=90000)
					{
						balance=balance-90000;
						System.out.println("balance is"+balance);
					}
					else if(subchoice==3&& balance>=2000)
					{
						balance=balance-2000;
						System.out.println("balance is"+balance);
					}
					
					else if(subchoice==4)
					{
					
						System.out.println("back to main menu");
					}
					else if(subchoice==1||subchoice==2||subchoice==3)
					{
						
						System.out.println("insufficient funds");
					}
					else
					{
						System.out.println("invalid choice");
					}
				}while(subchoice!=4);
			}
			else if(choice==2)
			{
				do
				{
					System.out.println("1.tshirt(500)");
					System.out.println("2.jeans(900)");
					System.out.println("3 kurta(2000");
					System.out.println("4. back to main menu");
					System.out.println("enter your choice");
					subchoice=sc.nextInt();
					if(subchoice==1&& balance>=500)
					{
						balance=balance-500;
						System.out.println("balance is"+balance);
					}
					else if(subchoice==2&& balance>=900)
					{
						balance=balance-900;
						System.out.println("balance is"+balance);
					}
					else if(subchoice==3&& balance>=2000)
					{
						balance=balance-2000;
						System.out.println("balance is"+balance);
					}
					else if(subchoice==1&&subchoice==2&&subchoice==3)
					{
						
						System.out.println("insufficient funds");
					}
					else if(subchoice==4)
					{
					
						System.out.println("back to main menu");
					}
					else
					{
						System.out.println("invalid choice");
					}
				}while(subchoice!=4);
			}
			else if(choice==3) {
				System.out.println("thank you");
			}
			else
			{
				System.out.println("invalid choice");
			}
			
			
		}while(choice!=3);
	}

	
}
