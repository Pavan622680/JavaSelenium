package files;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;

public class DynamicJson {
   
	@Test(dataProvider="booksData")
	public void addBook(String name,String id) {
		RestAssured.baseURI="http://216.10.245.166";
		given().header("Content-Type", "application/json").body(payload.Addbook(name,id)).when().post().then().extract().response().asString();
	}
   
	@DataProvider(name="booksData")
	public Object[][] getData() {
		return new Object[][] {{"pavan","32"},{"tsrt","42"}};
	}
}
