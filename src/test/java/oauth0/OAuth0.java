package oauth0;

import static io.restassured.RestAssured.given;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.testng.Assert;

import com.fasterxml.jackson.core.io.SegmentedStringWriter;

import io.restassured.path.json.JsonPath;
import pojo.API;
import pojo.GetCourse;
import pojo.WebAutomation;

public class OAuth0 {

	public static void main(String[] args) {
		
		String [] courseTitles= {"Selenium Webdriver Java","Cypress","Protractor","C#"};
		
		
		String response=given().log().all()
				.formParams("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com")
		        .formParams("client_secret", "erZOWM9g3UtwNRj340YYaK_W")
		        .formParams("grant_type", "client_credentials")
		        .formParams("scope", "trust")
		        .when()
		        .post("https://rahulshettyacademy.com/oauthapi/oauth2/resourceOwner/token").asString();
		         System.out.println(response);

		        //parsing
		        JsonPath jsonPath = new JsonPath(response);
		        String accessToken = jsonPath.getString("access_token");
		        System.out.println("access token is :"+accessToken);
		        
				/*
				 * String r2=given() .queryParams("access_token", accessToken) .when()
				 * .get("https://rahulshettyacademy.com/oauthapi/getCourseDetails") .asString();
				 * System.out.println(r2);
				 */
		        
		        
		     GetCourse gc=given() .queryParams("access_token", accessToken) 
		    		 .when()
					.get("https://rahulshettyacademy.com/oauthapi/getCourseDetails") .as(GetCourse.class);
		     
		     
		     System.out.println(gc.getInstructor());
		     System.out.println(gc.getLinkedIn());
		     System.out.println(gc.getCourses().getApi().get(1).getCourseTitle());
		     
		     
		     
		    List<API> apicourses= gc.getCourses().getApi();
		 
		  
		    for(int i=0;i<apicourses.size();i++)
		    {
		    	if(apicourses.get(i).getCourseTitle().equalsIgnoreCase("SoapUI Webservices testing"))
		    	{
		    		System.out.println(apicourses.get(i).getPrice());
		    }
		    		
		    }
		    
	
		   List<WebAutomation> mobilecourses=gc.getCourses().getWebAutomation();
		   for(int i=0;i<mobilecourses.size();i++)
		   {
			   System.out.println(mobilecourses.get(i).getCourseTitle());
		   }

				  ArrayList<String> a=new ArrayList<String> ();
				  
				  List<WebAutomation> w=gc.getCourses().getWebAutomation();
				  for(int j=0;j<w.size();j++)
				  {
					  a.add(w.get(j).getCourseTitle());
				  }
				  
				  List<String>expectedList=Arrays.asList(courseTitles);
				  
				  Assert.assertTrue(a.equals(expectedList));
			}
	}
	

