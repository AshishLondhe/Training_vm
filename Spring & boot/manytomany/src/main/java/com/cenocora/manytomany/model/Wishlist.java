package com.cenocora.manytomany.model;

import jakarta.persistence.*;
import java.util.List;

@Entity
@Table(name = "wishlists")
public class Wishlist {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private double unitPrice;
    private String companyName;

    @ManyToMany(mappedBy = "wishlists", fetch = FetchType.EAGER)
    private List<Investor> investors;

    public Wishlist() {}

    public Wishlist(double unitPrice, String companyName) {
        this.unitPrice = unitPrice;
        this.companyName = companyName;
    }

    // Getters and setters
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public double getUnitPrice() { return unitPrice; }
    public void setUnitPrice(double unitPrice) { this.unitPrice = unitPrice; }

    public String getCompanyName() { return companyName; }
    public void setCompanyName(String companyName) { this.companyName = companyName; }

    public List<Investor> getInvestors() { return investors; }
    public void setInvestors(List<Investor> investors) { this.investors = investors; }

    @Override
    public String toString() {
        return "Wishlist [id=" + id + ", companyName=" + companyName + ", unitPrice=" + unitPrice + "]";
    }
}
