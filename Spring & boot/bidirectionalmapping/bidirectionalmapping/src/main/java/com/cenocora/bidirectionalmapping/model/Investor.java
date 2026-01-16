package com.cenocora.bidirectionalmapping.model;
import jakarta.persistence.*;

@Entity
@Table(name="investor")
public class Investor {

    @Id
//    @GeneratedValue(strategy= GenerationType.AUTO)
    private int id;
    private String username;
    private String password;

    @OneToOne(cascade = CascadeType.ALL)
    @JoinColumn(name = "profile")
    private InvestorProfile investorProfile;
    // Default constructor
    public Investor() {
    }

    // Parameterized constructor
    public Investor(int id, String username, String password,InvestorProfile investorProfile) {
        this.id = id;
        this.username = username;
        this.password = password;
        this.investorProfile=investorProfile;
    }

    // Getters and Setters
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPassword() {
        return password;
    }

    public void setPassword(String password) {
        this.password = password;
    }

    public InvestorProfile getInvestorProfile(){
        return investorProfile;
    }

    // toString method
    @Override
    public String toString() {
        return "Investor{" +
                "id=" + id +
                ", username='" + username + '\'' +
                ", password='" + password + '\'' +
                '}';
    }
}
