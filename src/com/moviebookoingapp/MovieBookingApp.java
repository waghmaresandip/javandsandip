package com.moviebookoingapp;

import java.util.Scanner;

public class MovieBookingApp {
  public static void main(String[] args)
  {
	  String moviename="";
	  int ticketprize=0;
	  int choice=0;
	  int subchoice=0;
	  int tickets=0;
	  int totalcost=0;
	  int balance=1000;
	  Scanner sc=new Scanner(System.in);
	  do
	  {
		  System.out.println("moviebookingapp");
		  System.out.println("1.book ticket");
		  System.out.println("2.balance");
		  System.out.println("3.exit");
		  System.out.println("enter your choice");
		  choice=sc.nextInt();
		  if(choice==1)
		  {
			  
			  
			  System.out.println("1.saiyara(180)");
			  System.out.println("2.sant tukarama(150)");
			  System.out.println("3.pushpa 2(160)");
			//  System.out.println("4.exit");
			  System.out.println("enter your choice");
			   subchoice=sc.nextInt();
			 
			  if(subchoice==1)
			  {
				  moviename="saiyara";
				  ticketprize=180;
			  }
			  else  if(subchoice==2)
			  {
				  moviename="sant tukarama";
				  ticketprize=150;
			  }
			  else if(subchoice==3)
			  {
				  moviename="pushpa 2";
				  ticketprize=160;
			  }
			/*  else if(subchoice==4)
			  {
				  System.out.println("thank you");
				  System.out.println("back to main menu");
				  
			  }*/
			  else
			  {
				  System.out.println("invalid choice");
			  }
			  
			  System.out.println("enter number of tickets you want");
			  tickets=sc.nextInt();
			  totalcost=ticketprize*tickets;
			  if(totalcost<=balance) {
				  System.out.println("movie name is"+moviename);
				  System.out.println("totalcost is"+totalcost);
				  System.out.println("no of ticket are"+tickets);
				  System.out.println("remaing balance is"+(balance-totalcost));
			  }
			  else
			  {
				  System.out.println("totalcost is"+totalcost);
				  System.out.println("balance is"+balance);
			  }
			  
			  
			  
		  }
		  else if(choice==2)
		  {
			  if(totalcost<=balance) {
				  System.out.println("movie name is"+moviename);
				  System.out.println("totalcost is"+totalcost);
				  System.out.println("no of ticket are"+tickets);
				  System.out.println("remaing balance is"+(balance-totalcost));
			  }
			  else
			  {
				  System.out.println("totalcost is"+totalcost);
				  System.out.println("balance is"+balance);
			  } 
		  }
		  else if(choice==3)
		  {
			  System.out.println("thankyou");
			  
		  }
			  
			  
	  }while(choice!=3);
  }
	
}
