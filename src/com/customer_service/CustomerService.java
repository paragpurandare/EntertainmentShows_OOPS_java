package com.customer_service;
import java.util.ArrayList;
import java.util.Iterator;
import com.customers.*;
import com.interface_ticket.Show_Ticket;
import com.validations.*;

public class CustomerService  {
	
	public static ArrayList<Customer> customerList = new ArrayList<>();
	
	static {
		customerList.add(new Customer("Admin", "admin@booking.com", "admin123"));
        customerList.add(new Customer("John Doe", "john@gmail.com", "password123"));
        customerList.add(new Customer("Rahul Sharma", "rahul@outlook.com", "rahul#999"));
        customerList.add(new Customer("Alice Smith", "alice@yahoo.com", "alicePass1"));
        customerList.add(new Customer("Bhavna Patel", "bhavna@pune.org", "pune@1234"));
        customerList.add(new Customer("Charlie Day", "charlie@sunny.net", "alwaysDay1"));
        customerList.add(new Customer("Priya Mani", "priya@india.com", "mani#5678"));
        customerList.add(new Customer("Kevin Hart", "kevin@comedy.com", "laughOutLoud"));
	}
	
	public static void  registerCustomer(String name, String email, String pwd) throws DuplicateCustomerException, CustomerException {
		
		ValidatingInputs.chkEmailInput(email);
		ValidatingInputs.inputPwdValidation(pwd);
		
		
		Customer newCustomer = new Customer(name, email, pwd);
		
		for(Customer existingCustomer : customerList) {
			
			if(existingCustomer.equals(newCustomer)) {
				
				throw new DuplicateCustomerException("Registration Failed Email: " + email + "is already in use!");
			}
		}
		
		customerList.add(newCustomer);
		System.out.println("Registration Successful for " + name);
	}
	
	public static Customer login(String email, String pwd) throws CustomerException {
		
		ValidatingInputs.chkEmailInput(email);
		ValidatingInputs.inputPwdValidation(pwd);
		
		for(Customer c : customerList) {
			
			if(c.getEmail().equals(email) && c.getPassword().equals(pwd)) {
				
				return c;
			}
		}
		return null; // if login fails returns null
		
	}
	
	public static void deleteCustomer(String email) {
		
		Iterator<Customer> it = customerList.iterator();
		
		boolean found = false;
		
		while(it.hasNext()) {
			
			Customer c = it.next();
			
			if(c.getEmail().equals(email)) {
				
				it.remove();
				System.out.println("Customer with email " + email + "has been removed");
				found = true;
				break;
			}
		}
		if(!found) {
			
			System.out.println("Delete Failed! no customer found ");
		}
		
	}
	
	
	public static void showAllTickets(Customer c) {
		
		System.out.println("Your's Shows Wallet----------------");
		
		ArrayList<Show_Ticket> bookedTickets = c.getBookedTickets();
		
		for(Show_Ticket s: bookedTickets) {
			
			s.showTicket(c);
		}	
	}
	
	public static void showAllCustomers() {
		
		System.out.println("Registered Customers.....");
		
		for(Customer c : customerList) {
			
			System.out.println(c);
		}
	}
	  
	
}
