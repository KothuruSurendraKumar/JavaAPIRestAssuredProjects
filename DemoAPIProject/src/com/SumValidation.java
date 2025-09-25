package com;

import org.testng.Assert;
import org.testng.annotations.Test;

import files.payloads;
import io.restassured.path.json.JsonPath;

public class SumValidation {
	
	@Test
	public void validateSum() {
		JsonPath js = new JsonPath(payloads.mockJson());
		int size = js.getInt("courses.size()");
		int purchaseAmount = js.getInt("dashboard.purchaseAmount");
		int rate = 0;
		for (int i = 0; i < size; i++) {
			int price = js.get("courses[" + i + "].price");
			System.out.println(price);
			int copy = js.get("courses[" + i + "].copies");
			System.out.println(copy);
			rate = rate + (price * copy);
			System.out.println("rate: "+rate);
		}
		System.out.println("rate " + rate);
		Assert.assertEquals(rate, purchaseAmount);
	}

}
