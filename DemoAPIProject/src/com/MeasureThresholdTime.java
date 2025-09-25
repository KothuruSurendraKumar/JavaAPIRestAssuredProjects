package com;

import org.testng.Assert;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import io.restassured.response.Response;

public class MeasureThresholdTime {

	@Test
	public void timeMeasures() {
		// TODO Auto-generated method stub
		long threshold = 2000;
		
		Response response = RestAssured.get("https://reqres.in/api/users?page=2");
		long time = response.getTime();
		System.out.println("Time :"+time);
		Assert.assertTrue(time < threshold, "Time is limited");

	}

}
