package files;

public class payloads {
	
	public static String addPlace() {
		return "{\n"
				+ "  \"location\": {\n"
				+ "    \"lat\": -18.383494,\n"
				+ "    \"lng\": 3.427362\n"
				+ "  },\n"
				+ "  \"accuracy\": 50,\n"
				+ "  \"name\": \"King Virat House\",\n"
				+ "  \"phone_number\": \"(+91) 783 893 3937\",\n"
				+ "  \"address\": \"49, side layout, cohen 09\",\n"
				+ "  \"types\": [\n"
				+ "    \"shoe park\",\n"
				+ "    \"ehop\"\n"
				+ "  ],\n"
				+ "  \"website\": \"http://google.com\",\n"
				+ "  \"language\": \"French-IN\"\n"
				+ "}\n"
				+ "";
	}

	

	public static String updatePlace(String placeId, String address) {
		// TODO Auto-generated method stub
		return "{\n"
		+ "    \"place_id\":\"" + placeId + "\",\n"
		+ "    \"address\":\""+address+"\",\n"
		+ "    \"key\":\"qaclick123\"\n"
		+ "}";
	}
	
	public static String mockJson() {
		return "{\n"
				+ "  \"dashboard\": {\n"
				+ "    \"purchaseAmount\": 910,\n"
				+ "    \"website\": \"rahulshettyacademy.com\"\n"
				+ "  },\n"
				+ "  \"courses\": [\n"
				+ "    {\n"
				+ "      \"title\": \"Selenium Python\",\n"
				+ "      \"price\": 50,\n"
				+ "      \"copies\": 6\n"
				+ "    },\n"
				+ "    {\n"
				+ "      \"title\": \"Cypress\",\n"
				+ "      \"price\": 40,\n"
				+ "      \"copies\": 4\n"
				+ "    },\n"
				+ "    {\n"
				+ "      \"title\": \"RPA\",\n"
				+ "      \"price\": 45,\n"
				+ "      \"copies\": 10\n"
				+ "    }\n"
				+ "  ]\n"
				+ "}";
	}

}
