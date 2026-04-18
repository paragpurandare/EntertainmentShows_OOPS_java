package com.testCustomerService;
import java.util.Collections;
import java.util.Scanner;

import com.customer_service.*;
import com.validations.CustomerException;
import com.validations.DuplicateCustomerException;


public class testCustomerService {
	
	
	public static void main(String args[]) throws CustomerException, DuplicateCustomerException {
	
	Scanner sc = new Scanner(System.in);
	
	String wish;
	do {
		
	System.out.println("Enter 1. Add Customer /t 2. Login/t  3.showAllCustomers\t  4.sort by name\n"
			+ "5. sort by id\t"
			+ "6. delete a customer");
	
	 int choice =  sc.nextInt();
	 
	 switch(choice) {
	 	
	 case 1: 
		 System.out.println("Enter a Name, Email, Password");
		 CustomerService.registerCustomer(sc.next(), sc.next(), sc.next());
		 break;
	 case 2:
		 System.out.println("Enter an Email, Password");
		 CustomerService.login(sc.next(), sc.next());
		 break;
	 case 3:
		 System.out.println("All Customers----------------------------");
		 CustomerService.showAllCustomers();
		 break;
	 case 4:
		 CustomerService.customerList.sort((c1, c2) -> c1.getName().compareTo(c2.getName()));
		 System.out.println("Customers Sorted by Name-----");
		 CustomerService.showAllCustomers();
		 break;
	 case 5:
		 Collections.sort(CustomerService.customerList);
		 System.out.println("Customers Sorted by Id---------------------");
		 CustomerService.showAllCustomers();
		 break;
		 
	 case 6:
		 System.out.println("Enter a email id of customer to delete ");
		 CustomerService.deleteCustomer(sc.next());
		 break;
	 default:
		 break;
	 }
	 
	 System.out.println("Do you still want to Continue?" );
	 wish = sc.next();
	
	}while(wish.equals("Y") || wish.equals("y"));
	
	sc.close();
	}
}
