package oauth0;

import java.util.ArrayList;
import java.util.List;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;
import pojo.AddPlace;
import pojo.Location;
import static io.restassured.RestAssured.given;

public class SerializeTest2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		AddPlace place=new AddPlace();
		place.setAccuracy(50);
		place.setAddress("29, side layout, cohen 09");
		place.setLanguage("French-IN");
        place.setName("Frontline house");
        place.setPhone_number("(+91) 983 893 3937");
        place.setWebsite("https://rahulshettyacademy.com");
        place.setName("Abhishek");
        List<String> mylist=new ArrayList<String>();
        mylist.add("shoe park");
        mylist.add("shop");
        place.setTypes(mylist);
        Location l=new Location();
        l.setLat(-38.383494);
        l.setLng(33.427362);
        place.setLocation(l);
        
        RequestSpecification req=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key", "qaclick123")
        .setContentType(ContentType.JSON).build();
		//RestAssured.baseURI = "https://rahulshettyacademy.com";
		
		ResponseSpecification resspec=new ResponseSpecBuilder().expectStatusCode(200).expectContentType(ContentType.JSON).build();
		
		
		RequestSpecification res=given().spec(req)
		.body(place);
		
		Response response=res.when().post("/maps/api/place/add/json")
		.then().spec( resspec).extract().response();
		
		String responsestring=response.asString();
		System.out.println(responsestring);

	}

}
