package com.testEntertainmentService;
import java.util.Collections;
import java.util.Scanner;

import com.entertainment_service.*;
import com.shows.CategoryType;

public class testEntertainmentService {
	
	public static void main(String[] args) {
		
		String wish;
		Scanner sc = new Scanner(System.in);
		
		do {
			
			System.out.println("Enter 2. Get shows by category\t 3. Sort by title\n"
					+ "4. Sort by date\t 5. Sort by id\t 6. Sort by price\n"
					+ "7. deleteShow\t");
			
			int choice = sc.nextInt();
			
			switch(choice) {
			
			case 2:
				System.out.println("Enter the Category you want to search for 1.MOVIES, 2.DRAMA, 3.CONCERT : " );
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
					System.out.println("Ivalid Category");
					break;
				}
				break;
			case 3:
				EntertainmentService.getShows().sort((s1, s2) -> s1.getTitle().compareTo(s2.getTitle()));
				System.out.println("Shows Sorted by Title--------------------------");
				EntertainmentService.showAll();
				break;
			case 4:
				EntertainmentService.getShows().sort((s1, s2) -> s1.getEvent_date().compareTo(s2.getEvent_date()));
				System.out.println("Shows Sorted by Date--------------------------");
				EntertainmentService.showAll();
				break;
			case 5:
				Collections.sort(EntertainmentService.showsList);
				System.out.println("Shows Sorted by id--------------------------");
				EntertainmentService.showAll();
				break;
			case 6:
				EntertainmentService.getShows().sort((s1, s2) -> Double.compare(s1.getPrice(), s2.getPrice()));
				System.out.println("Shows Sorted by price--------------------------");
				EntertainmentService.showAll();
				break;
			case 7:
				System.out.println("Enter a id to delete: ");
				int id = sc.nextInt();
				EntertainmentService.deleteById(id);
				break;
			default:
				break;
			}
					
			System.out.println("Do you still wants to Continue ?: ");
			wish = sc.next();
		
		}while(wish.equals("Y") || wish.equals("y"));
		
		sc.close();
		return;
	}
}
