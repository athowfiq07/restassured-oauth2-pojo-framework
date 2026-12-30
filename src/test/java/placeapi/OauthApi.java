package placeapi;

import static io.restassured.RestAssured.*;
import static org.testng.Assert.assertEquals;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.serialanddeserial.Api;
import org.serialanddeserial.Courses;
import org.serialanddeserial.GetCourseDetails;
import org.serialanddeserial.Mobile;
import org.serialanddeserial.WebAutomation;
import org.utils.ReusableMethods;

public class OauthApi {
	public static void main(String[] args) {
		baseURI="https://rahulshettyacademy.com";
		String uri = "/oauthapi/oauth2/resourceOwner/token";
		Map<String,String> map = new HashMap<String, String>();
		map.put("client_id", "692183103107-p0m7ent2hk7suguv4vq22hjcfhcr43pj.apps.googleusercontent.com");
		map.put("client_secret", "erZOWM9g3UtwNRj340YYaK_W");
		map.put("grant_type", "client_credentials");
		map.put("scope", "trust");
		
		String authRes = given().log().all().formParams(map).
				when().post(uri).
		then().log().all().statusCode(200).extract().response().asString();
		
		String accessToken= ReusableMethods.jsonToString(authRes, "access_token");
		
		GetCourseDetails gs= given().log().all().queryParam("access_token", accessToken).
		when().get("/oauthapi/getCourseDetails").
		then().log().all().assertThat().statusCode(200).extract().response().as(GetCourseDetails.class);
		
		String instructor = gs.getInstructor();
		String expertise = gs.getExpertise();
		
		System.out.println(instructor);
		System.out.println(expertise);
		
		//task-1
		Courses courses = gs.getCourses();
		List<Api> api = courses.getApi();
		Api api2 = api.get(0);
		System.out.println("1.first course title : "+api2.getCourseTitle()+" ,first course price  :"+api2.getPrice());
		
		//task-2- print all automation course title
		int price=0;
		List<WebAutomation> webAutomation = courses.getWebAutomation();
		
		//task-3 total price of all courses
		List<Mobile> mobile = courses.getMobile();
		for(int i=0;i<api.size();i++) {
			int amt= Integer.parseInt(api.get(i).getPrice());
			price+=amt;
		}
		for(int i=0;i<mobile.size();i++) {
			int amt= Integer.parseInt(mobile.get(i).getPrice());
			price+=amt;
		}
		
		
		//task-4 expected course title price in api
		String expected= "SoapUI Webservices testing";
		for (Api a : api) {
		    if (a.getCourseTitle().equalsIgnoreCase(expected)) {
		        System.out.println("2. Price of " + expected + ": " + a.getPrice());
		        break;
		    }
		}
		
		// 3. Print the WebAutomation course title and price present in 2nd position (index 1)
		WebAutomation web = webAutomation.get(1);
		System.out.println("3."+web.getCourseTitle()+" : "+ web.getPrice());
		
		// 4. Print expected courseTitle price in WebAutomation
		String expectedWebCourse = "Cypress";
		for (WebAutomation w : webAutomation) {
		    if (w.getCourseTitle().equalsIgnoreCase(expectedWebCourse)) {
		        System.out.println("4. Price of " + expectedWebCourse + ": " + w.getPrice());
		        break;
		    }
		}
		
		// 5. Print the Mobile courseTitle and price present in 1st position
		Mobile firstMobile = mobile.get(0);
		System.out.println("5." + firstMobile.getCourseTitle() + " : " + firstMobile.getPrice());
		
		// 6. Print expected courseTitle price in Mobile
		String expectedMobile = "Appium-Mobile Automation using Java";
		for (Mobile m : mobile) {
		    if (m.getCourseTitle().equalsIgnoreCase(expectedMobile)) {
		        System.out.println("6. Price of " + expectedMobile + ": " + m.getPrice());
		        break;
		    }
		}
		// 7. Get all the course names under WebAutomation
		
		for (int i = 0; i < webAutomation.size(); i++) {
			WebAutomation webAutomation2 = webAutomation.get(i);
			System.out.println("7.Webautomation Course Titles :" + webAutomation2.getCourseTitle());
			int amt = Integer.parseInt(webAutomation.get(i).getPrice());
			price += amt;
		}

		// 8. Match expected list of courses with actual list under WebAutomation
		List<String> expWeb = Arrays.asList("Selenium Webdriver Java", "Cypress", "Protractor");
		List<String> actWeb = new ArrayList<String>();
		for (WebAutomation w : webAutomation) {
			actWeb.add(w.getCourseTitle());
		}
		assertEquals(expWeb, actWeb);
		System.out.println("8.webAutomation successfull");

		// 9. Match expected list of courses with actual list under mobile
		List<String> expMob = Arrays.asList("Appium-Mobile Automation using Java");
		List<String> actMob = new ArrayList<String>();
		for (Mobile w : mobile) {
			actMob.add(w.getCourseTitle());
		}
		assertEquals(expMob, actMob);
		System.out.println("9.Mobile successfull");
		
		// 10. Match expected list of courses with actual list under Api
		List<String> expApi= Arrays.asList("Rest Assured Automation using Java", "SoapUI Webservices testing");
		List<String> actApi= new ArrayList<String>();
		for(Api w : api) {
			actApi.add(w.getCourseTitle());
		}
		assertEquals(expApi, actApi);
		System.out.println("10.Api successfull");	
				
		
		System.out.println("11.total price = "+price );
	}

}
