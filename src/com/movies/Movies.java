package com.movies;
import com.shows.CategoryType;
import com.shows.EntertainmentShows;
import com.validations.InvalidDateException;
import com.interface_ticket.*;

import java.text.ParseException;
import java.util.Scanner;

import com.customers.*;

public class Movies extends EntertainmentShows implements Show_Ticket {

	String director;
	String genre;
	int screen_no;
	int duration;
	

	
	public Movies() {
		super();
		// TODO Auto-generated constructor stub
	}

	public Movies(String title,  String genre, double price, String event_date, String director, int screen_no, int duration) throws ParseException {
		super(title,CategoryType.MOVIE, price, event_date);
		
		this.director = director;
		this.genre = genre;
		this.screen_no = screen_no;
		this.duration = duration;
		// TODO Auto-generated constructor stub
	}

	public double bookTicket(Customer c, int quantity) {
		
		double finalPrice = this.price * quantity;
	    
	    System.out.println("Booking " + quantity + " seats for: " + this.title + " Total Paid: " + finalPrice);
	    
	    c.getBookedTickets().add(this);
	    
	    return finalPrice;
		
	}
	
	public void showTicket(Customer c) {
		
		    System.out.println("--- TICKET VOUCHER ---");
		    System.out.println("Customer Name:  " + c.getName());
		    System.out.print("\tCustomer Email: " + c.getEmail());
		    System.out.println("\tMovie: " + this.title);
		    System.out.println("\tScreen: " + this.screen_no);
		    System.out.println("Date: " + sdf.format(this.event_date));
		    System.out.println("Director: " + this.director); 
		    System.out.println("Genre: " + this.genre);
		    System.out.println("----------------------");
	}

	@Override
	public String toString() {
		
		return super.toString() +
				"Movies [director=" + director + ", genre=" + genre + ", screen_no=" + screen_no + ", duration="
				+ duration + "]";
	}

	@Override
	public void accept() throws InvalidDateException {
		// TODO Auto-generated method stub
		super.accept();
		System.out.println("Enter Director, Enter Genre, Enter Screen_no, Duration");
		Scanner sc = new Scanner(System.in);
		sc.next();
		sc.next();
		sc.nextInt();
		sc.nextInt();
		sc.close();
	}
	
	
}
