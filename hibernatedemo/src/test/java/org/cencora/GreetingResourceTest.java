package org.cencora;

import io.quarkus.test.junit.QuarkusTest;
import jakarta.inject.Inject;
import org.junit.jupiter.api.Test;

import static io.restassured.RestAssured.given;
import static org.hamcrest.CoreMatchers.is;
import static org.junit.jupiter.api.Assertions.assertEquals;

@QuarkusTest
class GreetingResourceTest {
//    @Test
//    void testHelloEndpoint() {
//        given()
//          .when().get("/hello")
//          .then()
//             .statusCode(200)
//             .body(is("Hello from Quarkus REST"));
//    }
    @Inject
    GreetingResource greetingResource ;

//    void testHello

//    @Test
//    void testHelloResource(){
//        assertEquals("Hello from Quarkus REST", greetingResource.hello());
//    }

    @Test
    void testHello() {
        assertEquals(greetingResource.hello(),"Hello from Quarkus REST");
    }

}