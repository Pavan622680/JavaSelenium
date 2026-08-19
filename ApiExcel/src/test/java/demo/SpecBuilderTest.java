package demo;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import static io.restassured.RestAssured.given;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class SpecBuilderTest {
    public static void main(String args[]) {
    	RequestSpecification req=new RequestSpecBuilder().setBaseUri("https://rahulshettyacademy.com").addQueryParam("key", "qaclick123").
    	setContentType(ContentType.JSON).build();
    	ResponseSpecification response=new ResponseSpecBuilder().expectStatusCode(200).build();
    	RequestSpecification res=given().spec(req).body("");
    	res.when().post().then().assertThat().statusCode(200).extract().response();
    }
}
