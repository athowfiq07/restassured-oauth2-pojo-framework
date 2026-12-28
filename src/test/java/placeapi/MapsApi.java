package placeapi;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.Assert;
import org.utils.ReusableMethods;

import io.restassured.path.json.JsonPath;

import io.restassured.response.Response;
import org.payload.RequestBodies;

public class MapsApi {

    public static void main(String[] args) throws IOException {

        baseURI = "https://rahulshettyacademy.com";
        Path path=Paths.get("D:\\AAA Greens class\\API Testing\\createplace.json");
        byte[] allBytes = Files.readAllBytes(path);
        String s= new String(allBytes);

        // create a new place
        String res = given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
                .body(s)
                .when().post("/maps/api/place/add/json")
                .then().log().all().assertThat().statusCode(200).header("server", equalTo("Apache/2.4.52 (Ubuntu)"))
                .body("status", equalTo("OK")).extract().response().asString();

        System.out.println(res);

        JsonPath jp = new JsonPath(res);
        String placeId = jp.getString("place_id");

        System.out.println(placeId);

        // update a place address
        String expectedAddress = "Ponmalai, Trichy";

        given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
                .body("{\r\n"
                        + "\"place_id\":\"" + placeId + "\",\r\n"
                        + "\"address\":\"" + expectedAddress + "\",\r\n"
                        + "\"key\":\"qaclick123\"\r\n"
                        + "}")
                .when().put("/maps/api/place/update/json")
                .then().log().all().statusCode(200);

        // get a updated place
        String getRes = given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeId)
                .when().get("/maps/api/place/get/json")
                .then().log().all().statusCode(200).extract().response().asString();

//        JsonPath jp2 = new JsonPath(getRes);
//        String actualAddress = jp2.getString("address");
        String actualAddress = ReusableMethods.jsonToString(getRes,"address");

        Assert.assertEquals(actualAddress, expectedAddress);

        System.out.println("Done");
    }
}