package oauth0;

import java.util.ArrayList;
import java.util.List;

import io.restassured.RestAssured;
import pojo.AddPlace;
import pojo.Location;
import static io.restassured.RestAssured.given;

public class SerializeTest {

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
        
        
		RestAssured.baseURI = "https://rahulshettyacademy.com";
		
		String response=given().queryParam("key","qaclick123")
		.body(place)
		.when().post("/maps/api/place/add/json")
		.then().assertThat().statusCode(200).extract().response().asString();
		System.out.println(response);

	}

}
