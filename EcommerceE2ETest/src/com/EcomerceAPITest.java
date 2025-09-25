package com;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.CreateProductResponse;
import pojo.Login;
import pojo.LoginResponse;
import pojo.OrderCreated;
import pojo.Orders;
import pojo.PlaceOrder;

import static io.restassured.RestAssured.*;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

public class EcomerceAPITest {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).build();
		ResponseSpecification res = new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON)
				.build();

		Login login = new Login();
		login.setUserEmail("kumar@don.com");
		login.setUserPassword("Kumar@123");

		
		RequestSpecification loginReq = given().spec(req).body(login).log().all();

		LoginResponse logRes = loginReq.when().post("/api/ecom/auth/login").then().spec(res).extract().response()
				.as(LoginResponse.class);

		System.out.println("Token " + logRes.getToken());
		System.out.println("Id " + logRes.getUserId());
		System.out.println("Message " + logRes.getMessage());

		String token = logRes.getToken();
		String userId = logRes.getUserId();

		// Create product
		RequestSpecification createProdReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("authorization", token).build();
		ResponseSpecification createProdRes = new ResponseSpecBuilder().expectStatusCode(201).build();

		RequestSpecification createProduct = given().log().all().spec(createProdReq).param("productPrice", "11600")
				.param("productName", "cat").param("productAddedBy", userId).param("productCategory", "fasion")
				.param("productSubCategory", "animals").param("productDescription", "Electroninc Products")
				.param("productFor", "All").multiPart("productImage",
						new File("//Users//surendra.k//Documents//selenium_files//API//randImage.jpg"));

		CreateProductResponse productCreated = createProduct.when().post("api/ecom/product/add-product").then()
				.spec(createProdRes).log().all().extract().response().as(CreateProductResponse.class);

		String prodId = productCreated.getProductId();
		System.out.println("prodId :" + prodId);

		// create product order
		PlaceOrder placeOrder = new PlaceOrder();
		Orders orders = new Orders();
		orders.setCountry("India");
		orders.setProductOrderedId(prodId);

		List<Orders> ordersList = new ArrayList<Orders>();
		ordersList.add(orders);

		placeOrder.setOrders(ordersList);

		RequestSpecification placeOrderReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("authorization", token).setContentType(ContentType.JSON).build();
		ResponseSpecification placeOrderRes = new ResponseSpecBuilder().expectStatusCode(201).build();

		RequestSpecification orderPlaceReq = given().log().all().spec(placeOrderReq).body(placeOrder);
		OrderCreated orderCreated = orderPlaceReq.when().post("api/ecom/order/create-order").then().log().all()
				.spec(placeOrderRes).extract().response().as(OrderCreated.class);

		List<String> orderIdList = orderCreated.getOrders();
		String orderId = orderCreated.getOrders().get(0);
		System.out.println(orderId);

		// Delete Product

		RequestSpecification delReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("authorization", token).build();
		String delResponse = given().spec(delReq).pathParam("productId", prodId).log().all().when()
				.delete("api/ecom/product/delete-product/{productId}").then().log().all().assertThat().statusCode(200)
				.extract().response().asString();
		JsonPath js = new JsonPath(delResponse);
		String message = js.get("message");

		System.out.println(message);

		// get order details
		RequestSpecification getOrderReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("authorization", token).build();

		String getResponse = given().log().all().spec(getOrderReq).queryParam("id", orderId)
		.when().get("api/ecom/order/get-orders-details")
		.then().log().all().assertThat().statusCode(200).extract().response().asString();
		
		System.out.println("FinalResponse "+getResponse);

	}

}
