package placeapi;

import static io.restassured.RestAssured.*;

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
		System.out.println("first course title : "+api2.getCourseTitle()+" ,first course price  :"+api2.getPrice());
		
		//task-2- print all automation course title
		int price=0;
		List<WebAutomation> webAutomation = courses.getWebAutomation();
		for(int i=0; i<webAutomation.size();i++) {
			WebAutomation webAutomation2 = webAutomation.get(i);
			System.out.println("Webautomation Course Titles :"+webAutomation2.getCourseTitle());
			int amt= Integer.parseInt(webAutomation.get(i).getPrice());
			price+=amt;
		}
		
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
		
			
		
		System.out.println("total price = "+price );
		
		
	}

}
