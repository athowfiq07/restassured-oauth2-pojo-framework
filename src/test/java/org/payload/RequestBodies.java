package org.payload;

public class RequestBodies {
	
	public static String createPlace() {
		String s="{\r\n"
				+ "  \"location\": {\r\n"
				+ "    \"lat\": -38.383494,\r\n"
				+ "    \"lng\": 33.427362\r\n"
				+ "  },\r\n"
				+ "  \"accuracy\": 50,\r\n"
				+ "  \"name\": \"Syslogic Technologies\",\r\n"
				+ "  \"phone_number\": \"7904974001\",\r\n"
				+ "  \"address\": \"Thiruverumbur, Trichy\",\r\n"
				+ "  \"types\": [\r\n"
				+ "    \"herbal park\",\r\n"
				+ "    \"shop\"\r\n"
				+ "  ],\r\n"
				+ "  \"website\": \"http://google.com\",\r\n"
				+ "  \"language\": \"Tamil\"\r\n"
				+ "}\r\n"
				+ "";
		
		return s;
	}
	
	public static String updatePlace(String place_id,String address) {
		String s="{\r\n"
				+ "\"place_id\": \""+place_id+"\",\r\n"
				+ "\"address\":\""+address+"\",\r\n"
				+ "\"key\":\"qaclick123\"\r\n"
				+ "}";
		
		return s;
	}
	
	public static String courseDetails() {
		String s = "{\r\n"
				+ "  \"dashboard\": {\r\n"
				+ "    \"purchaseAmount\": 910,\r\n"
				+ "    \"website\": \"rahulshettyacademy.com\"\r\n"
				+ "  },\r\n"
				+ "  \"courses\": [\r\n"
				+ "    {\r\n"
				+ "      \"title\": \"Selenium Python\",\r\n"
				+ "      \"price\": 50,\r\n"
				+ "      \"copies\": 6\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"title\": \"Cypress\",\r\n"
				+ "      \"price\": 40,\r\n"
				+ "      \"copies\": 4\r\n"
				+ "    },\r\n"
				+ "    {\r\n"
				+ "      \"title\": \"RPA\",\r\n"
				+ "      \"price\": 45,\r\n"
				+ "      \"copies\": 10\r\n"
				+ "    }\r\n"
				+ "  ]\r\n"
				+ "}\r\n"
				+ "";
		
		return s;

	}
	
	 public static String createBook(String isbn, String aisle) {
	        String s = "{\r\n"
	                + "\"name\":\"Learn SQL Automation with Java\",\r\n"
	                + "\"isbn\":\"" + isbn + "\",\r\n"
	                + "\"aisle\":\"" + aisle + "\",\r\n"
	                + "\"author\":\"Abinaya\"\r\n"
	                + "}";
	        return s;
	    }

	    public static String deleteBook(String id) {
	        String s = "{\r\n"
	                + "\"ID\":\"" + id + "\"\r\n"
	                + "}";
	        return s;
	    }
	
}
