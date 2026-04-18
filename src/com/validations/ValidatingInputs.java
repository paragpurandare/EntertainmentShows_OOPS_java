package com.validations;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;

import com.concert.ConcertPassType;

public class ValidatingInputs {
	
	
	public static void chkEmailInput(String email) throws CustomerException {
		
		String emailRegEx = "^[a-z][a-z0-9._-]*@[a-z]+\\.(com|org|net)$";
		
		if(!email.matches(emailRegEx)) {
			
			throw new CustomerException("Invalid Email id format Exception");
		}
	}
	
	public static void concertPassValidation(String concertPass, double price) throws ConcertPassException {
		
		try {
			ConcertPassType pass = ConcertPassType.valueOf(concertPass.toUpperCase());
			
			if(pass.getPrice() != price) {
				
				throw new ConcertPassException("Invalid Pass Cost Exception!");
			}
		}catch (IllegalArgumentException e) {
	        // If the pass name itself is wrong
	        throw new ConcertPassException("Invalid Pass Type! Choose Silver, Gold, Diamond, or VIP.");
	    }
		
	}
	
	public static void inputPwdValidation(String pwd) throws CustomerException {
		
		if(pwd.length() <= 7) {
			
			throw new CustomerException("Ivalid Password Length(must be > 7) Exception!");
		}
	}
	
	public static void inputDateValidation(String date) throws InvalidDateException, DateTimeParseException  {
		
		if(LocalDate.parse(date).isBefore(LocalDate.now())) {
			
			throw new InvalidDateException("The Given Date is Invalid, Should be greater than CurrentDate");
		}
	}
}
