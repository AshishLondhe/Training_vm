package com.example;

import io.quarkus.hibernate.orm.panache.PanacheEntity;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.Column;

@Entity
@Table(name = "users")
public class User extends PanacheEntity {
    @Column(unique = true, nullable = false)
    public String email;

    @Column(nullable = false)
    public String name;

    @Column(nullable = false)
    public String password;

    public static User findByEmail(String email) {
        return find("email", email).firstResult();
    }
}
