package com.cenocora.manytomany;

import com.cenocora.manytomany.model.Investor;
import com.cenocora.manytomany.model.Wishlist;
import com.cenocora.manytomany.Repository.InvestorRepository;
import com.cenocora.manytomany.Repository.WishlistRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import java.util.Arrays;

@SpringBootApplication
public class ManytomanyApplication implements CommandLineRunner {

    @Autowired
    private InvestorRepository investorRepository;

    @Autowired
    private WishlistRepository wishlistRepository;

    public static void main(String[] args) {
        SpringApplication.run(ManytomanyApplication.class, args);
    }

    @Override
    public void run(String... args) throws Exception {
        // Create investors
        Investor i1 = new Investor("investor1", "pass1");
        Investor i2 = new Investor("investor2", "pass2");

        // Create wishlists
        Wishlist w1 = new Wishlist(1000.0, "Apple");
        Wishlist w2 = new Wishlist(2000.0, "Microsoft");
        Wishlist w3 = new Wishlist(3000.0, "Google");

        // Assign wishlists to investors
        i1.setWishlists(Arrays.asList(w1, w2));
        i2.setWishlists(Arrays.asList(w2, w3));

        // Save investors (cascade will save wishlists too)
        investorRepository.saveAll(Arrays.asList(i1, i2));

        // Print investors with their wishlists
        System.out.println("\n=== Investors and their Wishlists ===");
        investorRepository.findAll().forEach(inv -> {
            System.out.println(inv.getUsername() + " has wishlists:");
            inv.getWishlists().forEach(w ->
                    System.out.println(" - " + w.getCompanyName() + " at price " + w.getUnitPrice())
            );
        });

        // Print wishlists with their investors
        System.out.println("\n=== Wishlists and their Investors ===");
        wishlistRepository.findAll().forEach(w -> {
            System.out.println(w.getCompanyName() + " (price " + w.getUnitPrice() + ") is linked to:");
            w.getInvestors().forEach(inv ->
                    System.out.println(" - " + inv.getUsername())
            );
        });
    }
}
