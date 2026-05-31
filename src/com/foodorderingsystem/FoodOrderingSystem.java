package com.foodorderingsystem;

import java.util.Scanner;

public class FoodOrderingSystem {
	public static void main(String[] args)
	{
		int bill=0;
		int choice=0;
		int quantity=0;
		String continueorder;
		Scanner sc=new Scanner(System.in);
		do
		{
			System.out.println("food ordering system");
			System.out.println("1.tea(20)");
			System.out.println("2.coffe(30)");
			System.out.println("3.pasta(150)");
			System.out.println("4.exit");
			System.out.println("enter your choice");
			choice=sc.nextInt();
			switch(choice)
			{
			case 1:
				System.out.println("enter number of quantity");
				quantity=sc.nextInt();
				
				
				bill+=quantity*20;
				break;
			case 2:
				System.out.println("enter number of quantity");
				quantity=sc.nextInt();
				
				
				bill+=quantity*30;
				break;
			
			case 3:
			System.out.println("enter number of quantity");
			quantity=sc.nextInt();
			
			
			bill+=quantity*150;
			break;
		
	case 4:
		System.out.println("thank you");
		continueorder="no";
		
		break;
		default:
			System.out.println("invalid choice");
			break;
	}
			System.out.println("do you want to continue press yes/no");
			continueorder=sc.next();
			
		}while(continueorder.equals("yes"));
		System.out.println("your bill is"+bill);
		
	}

	

}
