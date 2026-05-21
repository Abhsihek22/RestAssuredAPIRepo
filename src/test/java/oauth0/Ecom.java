package oauth0;

import static io.restassured.RestAssured.given;

import java.io.File;
import java.util.ArrayList;
import java.util.List;

import org.testng.Assert;

import ecompojo.LoginRequest;
import ecompojo.LoginResponse;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import pojo.OrderDetails;
import pojo.Orders;

public class Ecom {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		RequestSpecification req = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.setContentType(ContentType.JSON).build();

		LoginRequest login = new LoginRequest();
		login.setUserEmail("ArunShetty@gmail.com");
		login.setUserPassword("Welcome@123");
		RequestSpecification reqlogin = given().log().all().spec(req).body(login);
		LoginResponse loginResponse = reqlogin.when().post("/api/ecom/auth/login").then().log().all().extract()
				.response().as(LoginResponse.class);

		System.out.println(loginResponse.getToken());
		System.out.println(loginResponse.getUserId());
		System.out.println(loginResponse.getMessage());
		String userID = loginResponse.getUserId();
		String token = loginResponse.getToken();

		// add Product

		RequestSpecification addProductReqbasic = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization", token).build();

		RequestSpecification reqAddProductReq = given().log().all().spec(addProductReqbasic)
				.param("productName", "Laptop").param("productAddedBy", userID).param("productCategory", "fashion")
				.param("productSubCategory", "shirts").param("productPrice", "25000")
				.param("productDescription", "lenovo laptop").param("productFor", "men")
				.multiPart("productImage", new File("C:\\Users\\ABHISHEK\\OneDrive\\Pictures\\playwrightlogo.png"));

		String addprouctreq = reqAddProductReq.when().post("/api/ecom/product/add-product").then().log().all().extract()
				.response().asString();
		System.out.println(addprouctreq);
		JsonPath jsonPath = new JsonPath(addprouctreq);
		String productID = jsonPath.get("productId");
		System.out.println(productID);

		// create order

		RequestSpecification creatOrderBaseReq = new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
				.addHeader("Authorization", token).setContentType(ContentType.JSON).build();

		OrderDetails orderdetails = new OrderDetails();
		orderdetails.setCountry("India");
		orderdetails.setProductOrderedId(productID);

		List<OrderDetails> ordersDetailList = new ArrayList<OrderDetails>();
		Orders order = new Orders();
		order.setOrders(ordersDetailList);

		RequestSpecification creatOrderReq = given().log().all().spec(creatOrderBaseReq).body(order);

		String responseAddorder = creatOrderReq.when().post("/api/ecom/order/create-order").then().log().all().extract()
				.response().asString();

		System.out.println(responseAddorder);
		
		//Delete Product

		RequestSpecification deleteProdBaseReq=	new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com")
		.addHeader("authorization", token).setContentType(ContentType.JSON)
		.build();

		RequestSpecification deleteProdReq =given().log().all().spec(deleteProdBaseReq).pathParam("productId",productID);

		String deleteProductResponse = deleteProdReq.when().delete("/api/ecom/product/delete-product/{productId}").then().log().all().
		extract().response().asString();

		JsonPath js1 = new JsonPath(deleteProductResponse);

		Assert.assertEquals("Product Deleted Successfully",js1.get("message"));


	}

}
