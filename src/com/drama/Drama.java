package com.drama;
import com.shows.CategoryType;
import com.shows.EntertainmentShows;
import com.validations.InvalidDateException;
import com.interface_ticket.*;

import java.text.ParseException;
import java.util.Scanner;

import com.customers.*;

public class Drama extends EntertainmentShows implements Show_Ticket{
	
	private String playwright;    // The person who wrote the script
    private String theatreName;   // e.g., "The Royal Globe"
    private String subGenre;      // Tragedy, Comedy, Satire, Musical
    private int play_duration;    // Total time in minutes
    private boolean hasInterval;  // Does it have a break in the middle?

    public Drama() {
        super();
    }

    public Drama(String title, double price, String event_date, 
                 String playwright, String theatreName, String subGenre, 
                 int play_duration, boolean hasInterval) throws ParseException {
        
        super(title, CategoryType.DRAMA, price, event_date);
        this.playwright = playwright;
        this.theatreName = theatreName;
        this.subGenre = subGenre;
        this.play_duration = play_duration;
        this.hasInterval = hasInterval;
    }

    @Override
    public double bookTicket(Customer c, int quantity) {
        double total = this.price * quantity;
        System.out.println("Activating Stage Lights... Booking " + quantity + " seats for the Play: " + this.title);
        System.out.println("Paid total: " + total);
        c.getBookedTickets().add(this);
        return total;
    }

    @Override
    public void showTicket(Customer c) {
        System.out.println("\n========== DRAMA VOUCHER ==========");
        System.out.println("  AUDIENCE: " + c.getName().toUpperCase());
        System.out.println("  PRODUCTION: " + this.title);
        System.out.println("  WRITTEN BY: " + this.playwright);
        System.out.println("  GENRE: " + this.subGenre);
        System.out.println("  VENUE: " + this.theatreName);
        System.out.println("  RUN TIME: " + this.play_duration + " mins");
        System.out.println("  INTERMISSION: " + (hasInterval ? "15 Minutes" : "No Break"));
        System.out.println("  PERFORMANCE DATE: " + sdf.format(this.event_date));
        System.out.println("====================================\n");
    }

    @Override
    public String toString() {
        return super.toString() + String.format(" [Writer: %s, Genre: %s, Time: %d mins]", 
               playwright, subGenre, play_duration);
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


