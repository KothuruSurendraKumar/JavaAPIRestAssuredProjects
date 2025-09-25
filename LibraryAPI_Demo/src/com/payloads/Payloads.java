package com.payloads;

public class Payloads {
	
	public static String addBook(String isbn,String aisle) {
		String payload = "{\n"
				+ "	\"name\": \"Learn Appium\",\n"
				+ "    \"isbn\": \""+isbn+"\",\n"
				+ "    \"aisle\": \""+aisle+"\",\n"
				+ "    \"author\": \"King Ram\"\n"
				+ "}";
		return payload;
	}

}
