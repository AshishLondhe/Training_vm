package com.cencora.springdemo;

import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * Hello world!
 *
 */
public class App 
{
    public static void main( String[] args )
    {
//    	using xml based configuration
//        ApplicationContext context=new ClassPathXmlApplicationContext("spring.xml");
//        Ticket ticket=(Ticket)context.getBean("ticket");
//        ticket.raised();
//        
//        Ticket ticket1=(Ticket)context.getBean("ticket1");
//        ticket1.raised();
    	
//    	java  based
//    	ApplicationContext context=new AnnotationConfigApplicationContext(Spring.class);
//    	Ticket ticket=(Ticket) context.getBean(Ticket.class);
//    	ticket.raised();
    	
//    	ApplicationContext context=new AnnotationConfigApplicationContext(Spring.class);
//    	Ticket ticket=(Ticket) context.getBean("ticket");
//    	ticket.setId(101);
//    	ticket.setDesc("ac problem");
//    	ticket.raised();
//    
    	
    	//java annotation based
    	
//    	ApplicationContext context=new AnnotationConfigApplicationContext(Spring.class);
//    	Ticket ticket=(Ticket) context.getBean(Ticket.class);
//    	ticket.raised();
//    	
//    	ApplicationContext context=new AnnotationConfigApplicationContext(Spring.class);
//    	Ticket ticket=(Ticket) context.getBean("ticket");
//    	   ticket.setId(101);
//    	    ticket.setDesc("ac problem");
//    	    ticket.raised();
    	
    	
    	//using prototype in class ticket creat different instances 
//    	ApplicationContext context=new AnnotationConfigApplicationContext(Spring.class);
//    	Ticket ticket=(Ticket) context.getBean("ticket");
//    	Ticket ticket1=(Ticket) context.getBean("ticket");
//    	   ticket.setId(101);
//    	    ticket.setDesc("ac problem");
//    	   ticket.raised();
//    	   ticket1.setId(111);
//    	   ticket1.setDesc("path error");
//    	   ticket1.raised();
    	
    	
    	
   	ApplicationContext context=new AnnotationConfigApplicationContext(Spring.class);
    	Ticket ticket=(Ticket) context.getBean("ticket");
    	Ticket ticket1=(Ticket) context.getBean("ticket");
  	   		ticket.setId(101);
    	    ticket.setDesc("ac problem");
    	    Employe employe=context.getBean(Employe.class);
    	    employe.setId(0001);
    	    employe.setName("ashish");
    	   ticket.raised();
    	   ticket1.raised();
    	   
//    	
    	
    	
   	
    	
    }
}
