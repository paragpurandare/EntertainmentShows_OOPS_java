package com.entertainment_service;
import java.util.ArrayList;
import java.util.Iterator;

import com.concert.Concert;
import com.drama.Drama;
import com.movies.Movies;
import com.shows.*;


public class EntertainmentService {

	public static ArrayList<EntertainmentShows> showsList = new ArrayList<>();
	
	static {
		try {
			
		showsList.add(new Movies("Inception", "Sci-Fi", 250.0, "2026-05-10", "Christopher Nolan", 1, 148));
        showsList.add(new Movies("The Lion King", "Animated", 150.0, "2026-06-01", "Jon Favreau", 2, 118));
        showsList.add(new Movies("Interstellar", "Sci-Fi", 300.0, "2026-08-15", "Christopher Nolan", 3, 169));

        // --- DRAMAS ---
        // Matching: (title, price, event_date, playwright, theatreName, subGenre, play_duration, hasInterval)
        showsList.add(new Drama("Hamlet", 450.0, "2026-07-05", "William Shakespeare", "Globe Theatre", "Tragedy", 120, true));
        showsList.add(new Drama("Death of a Salesman", 350.0, "2026-09-20", "Arthur Miller", "Broadway", "Modern", 150, false));
        showsList.add(new Drama("Macbeth", 400.0, "2026-11-12", "William Shakespeare", "Royal Court", "Tragedy", 130, true));

        // --- CONCERTS ---
        // Matching: (title, price, event_date, artistName, venueType, concert_duration)
        showsList.add(new Concert("Eras Tour", 0.0, "2026-10-12", "Taylor Swift", "Stadium", 180));
        showsList.add(new Concert("Justice World Tour", 0.0, "2026-11-05", "Justin Bieber", "Arena", 120));
        showsList.add(new Concert("Coldplay: Spheres", 0.0, "2026-12-25", "Coldplay", "Open Air Grounds", 200));
        showsList.add(new Concert("Arijit Singh Live", 0.0, "2026-10-19", "Arijit Singh", "MCA Pune", 120));
        
		}
		catch(Exception e) {
			
			e.printStackTrace();
		}
	}
	
	public static void addShow(EntertainmentShows show) {
		
		showsList.add(show);
	}
	
	public static ArrayList<EntertainmentShows> getShows() {
		
		return showsList;
	}
	
	
	public static void showAll() {
		
		System.out.println("All the Shows.....");
		
		for(EntertainmentShows s : showsList) {
			
			System.out.println(s);
		}
	}
	
	public static EntertainmentShows findShowById(int id) {
	    for (EntertainmentShows show : showsList) {
	        if (show.getEvent_id() == id) {
	            return show; // Found it!
	        }
	    }
	    return null; // Show doesn't exist
	}
	
	public static EntertainmentShows findbyShowName(String name) {
		
		for(EntertainmentShows show: showsList) {
			
			if(show.getTitle().equalsIgnoreCase(name)) {
				
				return show; // Found it
			}
		}
		return null; //doesn't exists
	}
	
	public static void displayByCategory(CategoryType category) {
		System.out.println("--- Available " + category + "s ---");
	    boolean found = false;
	    
	    for (EntertainmentShows show : showsList) {
	        // Here is the 'Power of Category'
	        if (show.getCategory() == category) {
	            System.out.println(show); // Calls the specific Movies/Concert toString()
	            found = true;
	        }
	    }
	    
	    if (!found) {
	        System.out.println("No " + category + "s available at the moment.");
	    }
	}
	
	public static void deleteById(int id) {
		
		Iterator<EntertainmentShows> it = showsList.iterator();
		
		boolean found = false;
		
		while(it.hasNext()) {
			
			EntertainmentShows s = it.next();
			
			if(s.getEvent_id() == id) {
				
				it.remove();
				System.out.println("EntertainmentShows with id " + id + "has been removed");
				found = true;
				break;
			}
		}
		if(!found) {
			
			System.out.println("Delete Failed! no show found ");
		}
	}
	
}
