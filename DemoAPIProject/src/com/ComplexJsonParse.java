package com;

import files.payloads;
import io.restassured.path.json.JsonPath;

public class ComplexJsonParse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		JsonPath js = new JsonPath(payloads.mockJson());
		// 1.print no of cources in API
		int size = js.getInt("courses.size()");
		System.out.println("course size " + size);
		// print purchase amount
		int purchaseAmount = js.getInt("dashboard.purchaseAmount");
		System.out.println("PurchaseAmount " + purchaseAmount);
		String title = js.getString("courses[0].title");
		System.out.println(title);
		// get all titles in json
		for (int i = 0; i < size; i++) {
			String ti = js.get("courses[" + i + "].title");
			System.out.println(ti);
		}

		for(int i=0;i<size;i++) {
			String tit = js.getString("courses[" + i + "].title");
			if(tit.equalsIgnoreCase("Cypress")) {
				System.out.println("RPA copies"+js.get("courses[" + i + "].copies").toString());
				break;
			}
		}
		// count all prices and make sure it's equal to purchase amount
		int rate = 0;
		for (int i = 0; i < size; i++) {
			int price = js.get("courses[" + i + "].price");
			System.out.println(price);
			int copy = js.get("courses[" + i + "].copies");
			System.out.println(copy);
			rate = rate + (price * copy);
		}
		System.out.println("rate " + rate);

	}

}
