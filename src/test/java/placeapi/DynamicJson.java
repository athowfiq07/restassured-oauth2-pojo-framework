package placeapi;

import org.payload.RequestBodies;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;
import org.utils.ReusableMethods;

import static io.restassured.RestAssured.*;

public class DynamicJson {

    @Test(dataProvider = "booksName")
    public void addBook(String s1, String s2) {

        baseURI = "http://216.10.245.166";

        // 1. POST - Add Book
        String createRes = given().log().all()
                .header("Content-Type", "application/json")
                .body(RequestBodies.createBook(s1, s2))
                .when().post("/Library/Addbook.php")
                .then().log().all()
                .assertThat().statusCode(200)
                .extract().response().asString();

        String bookId = ReusableMethods.jsonToString(createRes, "ID");
        System.out.println("Created Book ID: " + bookId);

        // 2. GET - Get Book by ID
        String getRes = given().log().all()
                .queryParam("ID", bookId)
                .when().get("/Library/GetBook.php")
                .then().log().all()
                .assertThat().statusCode(200)
                .extract().response().asString();

        System.out.println("GET Response: " + getRes);

        // 3. DELETE - Delete Book by ID
        String deleteRes = given().log().all()
                .header("Content-Type", "application/json")
                .body(RequestBodies.deleteBook(bookId))
                .when().post("/Library/DeleteBook.php")
                .then().log().all()
                .assertThat().statusCode(200)
                .extract().response().asString();

        System.out.println("DELETE Response: " + deleteRes);
    }

    @DataProvider(name = "booksName")
    private String[][] getData() {
        return new String[][] {
            {"test", "1234"},
            {"java", "3445"},
            {"Pythom", "4543"},
            {"Selenium", "3535"}
        };
    }
}
