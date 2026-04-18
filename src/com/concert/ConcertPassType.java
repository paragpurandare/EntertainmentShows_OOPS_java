package com.concert;

public enum ConcertPassType {
	
	 SILVER(900), GOLD(2400), PLATINUM(4000), DIAMOND(7000), VIP(15000);
	 
	 
	 private int price;
	 
	 private ConcertPassType(int price) {
		 
		 this.price = price;
	 }

	 public int getPrice() {
		return price;
	}

	 public void setPrice(int price) {
		this.price = price;
	}
	
	 @Override
		public String toString() {
			return name()+" costs "+this.price;
		}
	 
}