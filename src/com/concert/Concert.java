package com.concert;
import com.shows.CategoryType;
import com.shows.EntertainmentShows;
import com.customers.*;
import com.interface_ticket.Show_Ticket;
import com.validations.ConcertPassException;
import com.validations.ValidatingInputs;

import java.text.ParseException;

public class Concert extends EntertainmentShows implements Show_Ticket {

    private String artistName;
    private String venueType; // Indoor/Outdoor
    private int concert_duration;

    public Concert(String title, double price, String event_date, 
                   String artistName, String venueType, int concert_duration) throws ParseException {
        super(title, CategoryType.CONCERT, price, event_date);
        this.artistName = artistName;
        this.venueType = venueType;
        this.concert_duration = concert_duration;
    }

    @Override
    public double bookTicket(Customer c, int quantity) {
        // In a real scenario, you'd ask the user for the Pass Name here or in Main
        // Let's assume we pass the choice from the Main Menu
        return 0; // We will handle the logic in a specialized method below
    }

    // Overloaded method to handle the Pass Logic
    public double bookConcertTicket(Customer c, int quantity, String passName, double amountPaid) throws ConcertPassException {
        
        // 1. Validate the Pass using your existing static method
    			
    			ValidatingInputs.concertPassValidation(passName, amountPaid);
    			
    			ConcertPassType pass = ConcertPassType.valueOf(passName.toUpperCase());
    			
    			double total = pass.getPrice() * quantity;
    	        
    	        // Add to customer's history
    	        c.getBookedTickets().add(this); 
    	        
    	        System.out.println("Success! " + quantity + " " + passName + " passes booked.");
    	        System.out.println("Paid Total : " + total);
    	        return total;
    	       
    	}

    @Override
    public void showTicket(Customer c) {
        System.out.println("\n***** CONCERT PASS *****");
        System.out.println("  FAN: " + c.getName());
        System.out.println("  Artist: " + this.artistName);
        System.out.println("  SHOW: " + this.title);
        System.out.println("  VENUE: " + this.venueType);
        System.out.println("  DATE: " + sdf.format(this.event_date));
        System.out.println("************************\n");
    }

    @Override
    public String toString() {
        // super.toString() gets the ID, Title, Category, Price, and Date from EntertainmentShows
        return super.toString() + 
               String.format(" [Artist: %s, Venue: %s, Duration: %d mins]", 
               this.artistName, this.venueType, this.concert_duration);
    }
    
    
}