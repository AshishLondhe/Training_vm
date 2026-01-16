package com.tickets;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public @interface Tester {
    int id();
    String name();
    String designation();
}
