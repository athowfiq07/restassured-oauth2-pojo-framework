package placeapi;
import org.payload.RequestBodies;
import io.restassured.path.json.JsonPath;

public class ComplexJson {

	public static void main(String[] args) {
		
		//. Print No of courses returned by API
		JsonPath jp = new JsonPath(RequestBodies.courseDetails());
		int size = jp.getInt("courses.size()");
		System.out.println(size);
		
		//Print Purchase Amount
		int amt = jp.getInt("dashboard.purchaseAmount");
		System.out.println(amt);
		
		//Print Title of the first course
		String fcname= jp.getString("courses.title[0]");
		System.out.println(fcname);
		
		//Print All course titles and their respective Prices
		for(int i=0; i<size; i++) {
			String title= jp.getString("courses.title["+i+"]");
			int price= jp.getInt("courses.price["+i+"]");
			System.out.println(title+"  :  "+price);	
		}
		
		System.out.println("");
		
		//Print no of copies sold by RPA Course
		String cname= "cypress";
		for(int i=0; i<size; i++) {
			String title= jp.getString("courses.title["+i+"]");
			int copy= jp.getInt("courses.copies["+i+"]");
			
			if(title.equalsIgnoreCase(cname)) {
				System.out.println(title+"  :  "+copy);
				break;
			}
				
		}
		
		System.out.println("");
		
		//Verify if Sum of all Course prices matches with Purchase Amount
		int actualamt =0;
		for(int i=0; i<size; i++) {
			int copy= jp.getInt("courses.copies["+i+"]");
			int price= jp.getInt("courses.price["+i+"]");	
			actualamt+=price*copy;
		}
		org.testng.Assert.assertEquals(amt, actualamt);
		System.out.println(amt+"  :  "+actualamt);
		
		
	

	}

}
