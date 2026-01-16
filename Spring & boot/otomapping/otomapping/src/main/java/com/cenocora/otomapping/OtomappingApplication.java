package com.cenocora.otomapping;

import com.cenocora.otomapping.Repository.InvestorProfileRepository;
import com.cenocora.otomapping.Repository.InvestorRepository;
import com.cenocora.otomapping.model.Investor;
import com.cenocora.otomapping.model.InvestorProfile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;


@SpringBootApplication
public class OtomappingApplication implements CommandLineRunner {

    @Autowired
    private InvestorRepository investorRepository;

    @Autowired
    private InvestorProfileRepository investorProfileRepository;

    public static void main(String[] args) {
        SpringApplication.run(OtomappingApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        //create objects of UserProfile
        InvestorProfile investorProfile1=new InvestorProfile(1,"Robert","ashis@gmail.com","876645627");
        InvestorProfile investorProfile2=new InvestorProfile(2,"happy","asfg@gmail.com","847646412");

        //Persist the UserProfile objects
       // investorProfileRepository.save(investorProfile1);
        //investorProfileRepository.save(investorProfile2);

        //crate objects of User
        Investor investor1=new Investor(1,"invest1","pwd1", investorProfile1);
        Investor investor2=new Investor(2,"invest2","pwd2", investorProfile2);

        //persist User objects
        investorRepository.save(investor1);
        investorRepository.save(investor2);

        // Example queries (uncomment to test)
//         System.out.println(investorRepository.findAll());
//         System.out.println(investorProfileRepository.findAll());

        // Fetch Investor by id and get their associated profile details
        Investor investor = investorRepository.findById(1).orElseThrow();
        System.out.println("Investor Email: " + investor.getInvestorProfile().getMail());

        // Update Investor Profile
//        investor.getInvestorProfile().setPhone("1234567890");
//        System.out.println("Updated Phone: " + investor.getInvestorProfile().getPhone());

        // Deleting an Investor
//        investorRepository.delete(investor2);


    }
}

