package com.customers;
import com.interface_ticket.Show_Ticket;
import java.util.ArrayList;
import java.util.Objects;

import com.shows.EntertainmentShows;

public class Customer implements Comparable<Customer> {
	
	private String name;
	private String email;
	private String pwd;
	private int cid;
	
	private static int cid_counter;
	private static int c_counter;
	ArrayList<Show_Ticket> bookedTickets;

	
	
	static {
		cid_counter = 2000;
		c_counter = 0;
	}
	
	public Customer() {
		cid_counter++;
		c_counter++;
		cid = cid_counter;
		name = "unkown";
	    email = "NA";
		pwd = "NA";	
		bookedTickets = new ArrayList<>();
	}

	public Customer(String name, String email, String pwd) {
		super();
		cid_counter++;
		c_counter++;
		cid = cid_counter;
		this.name = name;
		this.email = email;
		this.pwd = pwd;
		bookedTickets = new ArrayList<>();
	}
	
	

	public ArrayList<Show_Ticket> getBookedTickets() {
		return bookedTickets;
	} 

	public void setBookedTickets(ArrayList<Show_Ticket> bookedTickets) {
		this.bookedTickets = bookedTickets;
	}

	@Override
	public String toString() {
		return "Customer [name=" + name + ", email=" + email + ", cid=" + cid + "]";
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}
	
	public String getPassword() {
		
		return pwd;
	}


	public int getCid() {
		return cid;
	}
	
	public int getCount() {
		
		return c_counter;
	}

	@Override
	public int hashCode() {
		return this.email.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		
		if(obj instanceof Customer) {
			
			Customer c = (Customer) obj;
			
			return this.email.equals(c.email);
		}
		else {
			return false;
		}
	}
	

	@Override
	public int compareTo(Customer o) {
		
		if(this.cid < o.cid) {
			
			return -1;
		}
		
		else if(this.cid > o.cid) {
			
			return 1;
		}
	
		else {
			return 0;
		}
	}
	
}
