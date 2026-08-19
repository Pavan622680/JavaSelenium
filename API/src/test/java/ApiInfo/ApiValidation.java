package ApiInfo;
import io.restassured.RestAssured;
import static io.restassured.RestAssured.*;


public class ApiValidation {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
        // Validate Add place is working as expected
		//given[all input details], when[Submit the API] resource,http method and there[Validate the response]
		RestAssured.baseURI="http://rahulshettyacademy.com";
		given().log().all().queryParam("Key", "qaclick123").header("Content-Type","application/json")
		.body("{\r\n"
				+ "  \"location\": {\r\n"
				+ "    \"lat\": -38.383494,\r\n"
				+ "    \"lng\": 33.427362\r\n"
				+ "  },\r\n"
				+ "  \"accuracy\": 50,\r\n"
				+ "  \"name\": \"Pavan\",\r\n"
				+ "  \"phone_number\": \"(+91) 983 893 3937\",\r\n"
				+ "  \"address\": \"Bangalore, India\",\r\n"
				+ "  \"types\": [\r\n"
				+ "    \"shoe park\",\r\n"
				+ "    \"shop\"\r\n"
				+ "  ],\r\n"
				+ "  \"website\": \"http://google.com\",\r\n"
				+ "  \"language\": \"French-IN\"\r\n"
				+ "}").when().post("maps/api/place/add/json").then().assertThat().statusCode(200);
	}

}
