package demo;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.path.json.JsonPath;
import io.restassured.specification.RequestSpecification;
import pojo.LoginRequest;

import static io.restassured.RestAssured.given;

public class ECommerceAPI {

	public static void main(String[] args) {
		RequestSpecification req=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").setContentType(ContentType.JSON).build();
		LoginRequest loginRequest=new LoginRequest();
		loginRequest.setUserEmail("rahulshetty@gmail.com");
		loginRequest.setUserPassword("Iamking@000");
		RequestSpecification reqLogin=given().spec(req).body(loginRequest);
		String response=reqLogin.when().post("/api/ecom/auth/login").then().extract().response().asString();
		JsonPath jsonPath = new JsonPath(response);
		String accessToken = jsonPath.getString("access_token");
		System.out.println(accessToken);
		
		//Add Product
		RequestSpecification req1=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addHeader("authorization", accessToken).build();
		

	}

}
