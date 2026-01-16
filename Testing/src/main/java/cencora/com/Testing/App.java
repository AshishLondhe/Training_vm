package cencora.com.Testing;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
        System.out.println( "Hello World!" );
//        System.out.println("euuuu");
//        greeting();
    }
    public String greeting(){
        return "Hello";
    }

    public LocalDate getDate() {
       
        return LocalDate.now();
    }
    
//    public void doThisBeforeAll() {
//    	System.out.println("this will executes befor all");
//    	
//    }


}
