package resources;

import java.util.ArrayList;
import java.util.List;

import pojo.GooglePostBody;
import pojo.Location;

public class TestDataBuild {
	
	public GooglePostBody addPlacePayload(String name,String address,String language) {
		GooglePostBody b = new GooglePostBody();
		b.setAccuracy(50);
		b.setName(name);
		b.setPhone_number("6968396");
		b.setAddress(address);
		b.setWebsite("https://www.king.com");
		b.setLanguage(language);
		List<String> listTypes = new ArrayList<>();
		listTypes.add("shoe park");
		listTypes.add("Shoe");
		b.setTypes(listTypes);
		Location l = new Location();
		l.setLat(-34.5678);
		l.setLng(34.5678);
		b.setLocation(l);
		return b;
	}
	
	public String getDeletePayload(String placeId) {
		return "{\n"
				+ "\"place_id\": \""+placeId+"\"\n"
				+ "}";
	}

}
