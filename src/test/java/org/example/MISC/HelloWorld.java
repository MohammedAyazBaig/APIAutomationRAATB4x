package org.example.MISC;

import io.restassured.RestAssured;
import org.testng.annotations.Test;

public class HelloWorld {

    @Test
    public void post(){
        RestAssured.given().baseUri("https://restful-booker.herokuapp.com/ping")
                .when().get()
                .then().log().all().statusCode(201);
                System.out.println("Hello World");
    }
}

