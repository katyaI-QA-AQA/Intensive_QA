package org.example;

import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.Matchers.equalTo;

public class PostmanEchoTest {
    @Test
    void testGetRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .queryParam("foo1", "bar1")
                .queryParam("foo2", "bar2")
                .when()
                .get("/get")
                .then()
                .statusCode(200)
                .body("args.foo1", equalTo("bar1"))
                .body("args.foo2", equalTo("bar2"));
    }
    @Test
    void testPostRawText() {
        String myText = "Hello Aston!";
        given()
                .baseUri("https://postman-echo.com")
                .contentType("text/plain; charset=UTF-8")
                .body(myText)
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("data", equalTo(myText));
    }
    @Test
    void testPostFormData() {
        given()
                .baseUri("https://postman-echo.com")
                .contentType("application/x-www-form-urlencoded; charset=UTF-8")
                .formParam("extra", "value")
                .when()
                .post("/post")
                .then()
                .statusCode(200)
                .body("form.extra", equalTo("value"));
    }
    @Test
    void testPutRequest() {
        given()
                .baseUri("https://postman-echo.com")
                .body("updated data")
                .when()
                .put("/put")
                .then()
                .statusCode(200)
                .body("data", equalTo("updated data"));
    }
}
