package cencora.com.Testing;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;

public class AppTest {

     @Test
//     @Disabled      //it will disable this test case 
//     @Order(2)       // shows the order of execution 
     public void testGreeting() {
         App app = new App();
         String actual = app.greeting();
         String expected = "Hello";
         assertEquals(expected, actual); //assertNotEquals expected value is "hello"
         System.out.println("greeting tested succesfully");
     }

    @Test
//    @Order(1)
    public void testGetDate() {
        assertEquals(java.time.LocalDate.now(),new App().getDate());
        System.out.println("date tested succesfully");
    }
    @BeforeAll
    public static void doThisBeforeAll() {
    	System.out.println("before all");
    }
    @AfterAll
    public static void doThisAfterAll() {
    	System.out.println("After  all");
    }
    
    @BeforeEach
    public void doThisBeforEach() {
    	System.out.println("Before each test case.....");
    }
    
    @AfterEach
    public void doThisAfterEach() {
    	System.out.println("After each test case.....");
    }
    
//    java -jar  demo-1.0-snapchat
}
