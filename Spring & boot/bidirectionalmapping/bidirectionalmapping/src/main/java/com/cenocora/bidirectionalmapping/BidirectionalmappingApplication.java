package com.cenocora.bidirectionalmapping;

import com.cenocora.bidirectionalmapping.Repository.InvestorProfileRepository;
import com.cenocora.bidirectionalmapping.Repository.InvestorRepository;
import com.cenocora.bidirectionalmapping.model.Investor;
import com.cenocora.bidirectionalmapping.model.InvestorProfile;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;



@SpringBootApplication
public class BidirectionalmappingApplication implements CommandLineRunner {

    @Autowired
    private InvestorRepository investorRepository;

    @Autowired
    private InvestorProfileRepository investorProfileRepository;

    public static void main(String[] args) {
        SpringApplication.run(BidirectionalmappingApplication.class, args);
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
         System.out.println(investorRepository.findAll());
         System.out.println(investorProfileRepository.findAll());

//         Fetch Investor by id and get their associated profile details
        Investor investor = investorRepository.findById(1).orElseThrow();
        System.out.println("Investor Email: " + investor.getInvestorProfile().getMail());

        InvestorProfile investorProfile = investorProfileRepository.findById(1).orElseThrow();
        System.out.println("Investor Username: " + investorProfile.getInvestor().getUsername());

//

    }
}