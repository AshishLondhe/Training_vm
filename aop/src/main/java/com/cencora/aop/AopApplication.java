package com.cencora.aop;

import com.cencora.aop.AppService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.EnableAspectJAutoProxy;

@SpringBootApplication
@EnableAspectJAutoProxy
public class AopApplication implements CommandLineRunner {

    //@Autowired
    private AppService appService;

    public AopApplication(AppService appService) {
        this.appService = appService;
    }

    public static void main(String[] args) {
        SpringApplication.run(AopApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        //AppService appService=new AppService();
        System.out.println(appService.serve());
//		try {
//			appService.serve();
//		}catch(Exception e) {
//			//e.printStackTrace();
//			System.out.println(e.getMessage());
//		}
    }
}