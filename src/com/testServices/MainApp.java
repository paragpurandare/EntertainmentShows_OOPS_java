package com.testServices;
import com.entertainment_service.*;
import com.shows.CategoryType;
import com.validations.*;
import com.interface_ticket.Show_Ticket;
import java.util.Scanner;
import com.concert.Concert;
import com.customer_service.*;
import com.customers.Customer;
import com.shows.EntertainmentShows;



public class MainApp {

	static Customer c1;
	public static void  main(String[] args) throws CustomerException, DuplicateCustomerException, ConcertPassException {
		
		Scanner sc = new Scanner(System.in);
		String wish;
		System.out.println("Welcome to the Entertainment Shows booking System-----------");
		System.out.println("Enter 1. if Existing User Login\t 2. Register if new User");
		int choice = sc.nextInt();
		
		switch(choice) {
		case 1:
			
			System.out.println("Enter an email and password: ");
			String email = sc.next();
			String pwd = sc.next();
			
			c1 = CustomerService.login(email, pwd);
			break;
			
		case 2:
			
			System.out.println("Enter a Name, Email, Password");
			CustomerService.registerCustomer(sc.next(), sc.next(), sc.next());
			
			System.out.println("Enter a email, Password ");
			c1 = CustomerService.login(sc.next(), sc.next());
			if(c1 != null) {
				System.out.println("Logged in Successfully");
			}
			else {
				System.out.println("Incorrect email or password");
			}
			break;
		}
		
		do {
			
			System.out.println("Enter 1. Get Shows by Category\t  2.Book a Ticket\t 3.Show All Tickets");
			choice = sc.nextInt();
			
			switch(choice) {
				
			case 1:
				System.out.println("Enter a Category u want to Search: 1.Movie\t 2.Drama\t 3.Concert");
				int category = sc.nextInt();
				switch(category) {
				
				case 1:
					System.out.println("Displaying All Movies--------------------");
					EntertainmentService.displayByCategory(CategoryType.MOVIE);
					break;
				case 2:
					System.out.println("Displaying All Dramas--------------------");
					EntertainmentService.displayByCategory(CategoryType.DRAMA);
					break;
				case 3:
					System.out.println("Displaying All Concerts--------------------");
					EntertainmentService.displayByCategory(CategoryType.CONCERT);
					break;
				default:
					System.out.println("Invlalid Category Choice");
					break;
				}
				break;
			case 2:
				System.out.println("Enter Show Id to book ticket and no of seats");
				
				int id = sc.nextInt();
				int quantity = sc.nextInt();
				
				EntertainmentShows selected = EntertainmentService.findShowById(id);
				if (selected == null) {
                    System.out.println("Show not found!");
				}
				else if(selected instanceof Concert) {
					
					System.out.println("Enter a Pass: GOLD, SILVER, VIP, DIAMOND");
					String passName = sc.next();
					System.out.println("Enter an Amount to Pay for SILVER(900), GOLD(2400)\n "
							+ "PLATINUM(4000), DIAMOND(7000), VIP(15000) : ");
					double amount = sc.nextFloat();
					
					((Concert) selected).bookConcertTicket(c1, quantity, passName, amount);
					((Show_Ticket) selected).showTicket(c1);
					
				}
				else {
					((Show_Ticket) selected).bookTicket(c1, quantity);
					((Show_Ticket) selected).showTicket(c1);
				}
				break;
			case 3:		
				CustomerService.showAllTickets(c1);
				break;	
			}
			
			
		 System.out.println("Do you want to Continue? ");
		 wish = sc.next();
		 
		 
		}while(wish.equals("Y") || wish.equals("y"));
		
		sc.close();
	}
}
