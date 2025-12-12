import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.Assert;

import static io.restassured.RestAssured.given;
import static io.restassured.RestAssured.when;
import static org.hamcrest.Matchers.equalTo;

public class FirstRestAssuredProgram {

    public static void main(String[] args) {

        RestAssured.baseURI= "https://rahulshettyacademy.com";
        String responseResult = given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json").body("{\n" +
                "  \"location\": {\n" +
                "    \"lat\": -38.383494,\n" +
                "    \"lng\": 33.427362\n" +
                "  },\n" +
                "  \"accuracy\": 50,\n" +
                "  \"name\": \"Shivam Saxena\",\n" +
                "  \"phone_number\": \"6306374480\",\n" +
                "  \"address\": \"Triveni Nagar Lucknow\",\n" +
                "  \"types\": [\n" +
                "    \"shoe park\",\n" +
                "    \"shop\"\n" +
                "  ],\n" +
                "  \"website\": \"http://google.com\",\n" +
                "  \"language\": \"French-IN\"\n" +
                "}")
                .when().post("/maps/api/place/add/json")
                .then().assertThat().statusCode(200).body("status",equalTo("OK")).body("scope",equalTo("APP"))
                .header("Connection","Keep-Alive").extract().response().asString();

        System.out.println("API Response for POST==========================");
        System.out.println(responseResult);
        System.out.println("===============================================");

        System.out.println("Fetch all values using jsonpath");
        JsonPath js = new JsonPath(responseResult);

        String id = js.getString("id");
        System.out.println(id);

        String placeID= js.getString("place_id");
        System.out.println(placeID);


        //update the address
        String updateAddress= "Bengaluru";
        given().log().all().queryParam("key","qaclick123").header("Content-Type","application/json").body("{\n" +
                "    \"place_id\": \""+placeID+"\",\n" +
                "    \"address\": \""+updateAddress+"\",\n" +
                "    \"key\": \"qaclick123\"\n" +
                "}")
                .when().put("/maps/api/place/update/json")
                .then().assertThat().statusCode(200);
        //validate address is updated or not

        String getresponseResult = given().log().all().queryParam("key","qaclick123").queryParam("place_id",placeID).when().get("/maps/api/place/add/json")
                .then().body("address",equalTo(updateAddress)).extract().response().asString();

        System.out.println("API Response==========================");
        System.out.println(getresponseResult);
        System.out.println("======================================");

        JsonPath js1 = new JsonPath(getresponseResult);
        String actualAddressFromResponse = js1.getString("address");
        Assert.assertEquals(actualAddressFromResponse,updateAddress);

    }

}
