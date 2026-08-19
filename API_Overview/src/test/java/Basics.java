import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;

import static io.restassured.RestAssured.*;
import static org.hamcrest.Matchers.*;

import org.testng.Assert;

import files.Reusable;
import files.payload;

public class Basics {
   public static void main(String[] args) {
	   //given ,when and then
	   RestAssured.baseURI="https://rahulshettyacademy.com/";
	   String response=given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
	   .body(payload.AddPlace()).when().post("/maps/api/place/add/json").then().log().all().assertThat().statusCode(200)
	   .body("scope", equalTo("APP")).extract().response().asString();
	   JsonPath js=new JsonPath(response);
	   String placeid=js.get("place_id");
	   System.out.println(placeid);
	   
	   //update
	   String newaddress="70 Summer walk, USA";
	   String response1=given().log().all().queryParam("key", "qaclick123").header("Content-Type", "application/json")
	   .body("{\r\n"
	   		+ "\"place_id\":\""+placeid+"\",\r\n"
	   		+ "\"address\":\""+newaddress+"\",\r\n"
	   		+ "\"key\":\"qaclick123\"\r\n"
	   		+ "}").when().put("/maps/api/place/update/json").then().log().all().extract().response().asString();
	   JsonPath js1=new JsonPath(response1);
	   String msg=js1.get("msg");
	   System.out.println(msg);
	   
	   //get place
	   String getplacename=given().log().all().queryParam("key", "qaclick123").queryParam("place_id", placeid).when().get("/maps/api/place/get/json")
	   .then().extract().response().asString();
	   JsonPath js2=Reusable.rawToJson(getplacename);
	   String actualaddress=js2.get("address");
	   Assert.assertEquals(newaddress, actualaddress);
   }
   
  
}
