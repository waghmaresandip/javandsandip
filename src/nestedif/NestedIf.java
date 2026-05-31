package nestedif;

import java.util.Scanner;

public class NestedIf {

	public static void main(String[] args)
	{
		/*int marks=87;
		if(marks>=35)
		{
			if(marks>=60)
			{
		
		
			if(marks>=85)
			{
				System.out.println("distinction");
			}
			else if(marks<85&&marks>=60)
				{
					System.out.println("first class");
				
				}
			}
			else if(marks<60&&marks>=35)
			{
				System.out.println("pass");
			}
			
				
				
					
				
				
			}
		
		else
		{
			System.out.println("fail");
		}*/
		/*Scanner sc=new Scanner(System.in);
		int balance=10000;
		System.out.println("ENTER AMOUNT TO BE WITHDRAWN");
		int amount=sc.nextInt();
		if(amount>0)
		{
			if(amount<=balance)
			{
				if(amount%100==0||amount%500==0)
				{
					System.out.println("balance is"+(balance-amount));
				}
				else
				{
					System.out.println("enter multiple of 100 and 500");
				}
			}
			else
			{
				System.out.println("insufficien funds");
			}
		}
		else
		{
			System.out.println("invalid amount");
		}*/
		/*int productprize=600;
		boolean isprimeuser=false;
		if(productprize>500)
		{
			if(isprimeuser)
			{
				double disscount=productprize*0.30;
				System.out.println("final prize to pay is"+(productprize-disscount));
			}
			else
			{
				double disscount=productprize*0.20;
				System.out.println("final prize to pay is"+(productprize-disscount));
			}
		}
		else
		{
			System.out.println("no disscount");
		}*/
		/*Scanner sc=new Scanner(System.in);
		System.out.println("enter your age");
		int age=sc.nextInt();
		System.out.println("enter your marks");
		int marks=sc.nextInt();
		System.out.println("enter your cast");
		String cast=sc.next();
		if(age>=18&&age<=25)
		{
			if(marks>=60)
			{
				if(marks>85)
				{
					System.out.println("addmition granted under merit list");
				}
				else if(marks<85&&marks>=60)
				{
					if(cast.equals("st")||cast.equals("sc"))
					{
						System.out.println("admition granted under reservation seat");
					}
					else
					{
						System.out.println("access granted under genral seat");
					}
				}
			}
			else
			{
				System.out.println("access denied marks should be greater than 60");
			}
		}
		else
		{
			System.out.println("access denied age should be in betwwen 18 and 25");
		}*/
		
		
		}
}
