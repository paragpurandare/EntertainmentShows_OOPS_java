package com.interface_ticket;
import com.customers.Customer;


public interface Show_Ticket {

	double bookTicket(Customer c, int quantity);
	
	void showTicket(Customer c);
}


