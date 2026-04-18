package com.shows;
import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.util.Date;
import java.util.Scanner;

import com.validations.InvalidDateException;
import com.validations.ValidatingInputs;

import java.text.ParseException;


public class EntertainmentShows implements Comparable<EntertainmentShows>{
	
	int event_id;
	protected String title;
	protected double price;
	static int eventid_counter;
	static int event_counter;
	protected Date event_date;
	CategoryType category;
	protected static SimpleDateFormat sdf;
	
	static {
		sdf = new SimpleDateFormat("yyyy-MM-dd");
		eventid_counter = 100;
		event_counter = 0;
	}
	public EntertainmentShows() {
		eventid_counter++;
		event_counter++;
		event_id= eventid_counter;
		title = "NA";
		price = 0.0;
	}
	
	public EntertainmentShows(String title, CategoryType category, double price,  String event_date) throws ParseException  {
		super();
		eventid_counter++;
		event_counter++;
		event_id= eventid_counter;
		this.title = title;
		this.category = category;
		this.price = price;
		this.event_date = sdf.parse(event_date);
	}

	public int getEvent_id() {
		return event_id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public double getPrice() {
		return price;
	}
	
	
	public Date getEvent_date() {
		return event_date;
	}

	public void setEvent_date(Date event_date) {
		this.event_date = event_date;
	}

	public void setPrice(double price) {
		this.price = price;
	}

	public CategoryType getCategory() {
		return category;
	}
	
	public int getTotalEvents() {
		
		return event_counter;
	}
	
	public void accept() throws InvalidDateException {
		
		System.out.println("Enter Title, double price ");
		Scanner sc = new Scanner(System.in);
		String title = sc.next();
		double price = sc.nextDouble();
		
		System.out.println("Enter a Date in Format yyyy-MM-dd");
		
		ValidatingInputs.inputDateValidation(sc.next());	
	}

	@Override
	public String toString() {
		return "EntertainmentShows title =" + title + "\t event_id=" + event_id + "\t price=" + price + "\t Date=" + sdf.format(event_date) + "\n category="
				+ category + "";
	}

	@Override
	public int compareTo(EntertainmentShows o) {
		// TODO Auto-generated method stub
		
		if(this.event_id < o.event_id) {
			return -1;
		}
		else if(this.event_id > o.event_id) {
			return 1;
		}
		else {
			return 0;
		}	
	}
}
