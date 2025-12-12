import com.github.scribejava.core.model.Response;
import io.restassured.RestAssured;
import io.restassured.path.json.JsonPath;
import org.testng.annotations.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class SecondRestAssuredProgram {
    String bookId;
    SecondRestAssuredProgram(String bookId)
    {
        RestAssured.baseURI="http://216.10.245.166";
        this.bookId = bookId;
    }


    @Test
    public void bookCreateAPI()
    {

        String res = given().log().all().header("Content-Type","application/json")
                .body(InputPayloads.getBookDetails("JAVA Selenium","JAVA23786874","JAVA"))

                .when().post("/Library/Addbook.php")

                .then().assertThat().statusCode(200).body("Msg",equalTo("successfully added")).extract().response().asString();

        JsonPath js = new JsonPath(res);
        bookId = js.getString("ID");



    }

    @Test
    public void bookDeleteAPI()
    {
        String deleteResponse = given().log().all().header("Content-Type","application/json")
                .body(InputPayloads.deletebookPayLoad(bookId))
                .when().delete("/Library/DeleteBook.php")
                .then().assertThat().statusCode(200).body("msg",equalTo("book is successfully deleted")).extract().response().asString();
        System.out.println("Delete Response:"+deleteResponse);

        //getbook

        String getBookAfterDelete = given().log().all().header("Content-Type","application/json").queryParam("ID",bookId)
                .when().delete("/Library/GetBook.php")
                .then().assertThat().statusCode(404).body("msg",equalTo("The book by requested bookid / author name does not exists!")).extract().response().asString();
        System.out.println("getBookAfterDelete: "+getBookAfterDelete);

    }

    public static void main(String[] args) {

        SecondRestAssuredProgram obj = new SecondRestAssuredProgram("");
        obj.bookCreateAPI();
        obj.bookDeleteAPI();

    }

}
