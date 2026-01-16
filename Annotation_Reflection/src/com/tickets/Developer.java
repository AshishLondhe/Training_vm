package com.tickets;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

@Retention(RetentionPolicy.RUNTIME)
public//RetentionPolicy is one time of enumerator
@interface Developer{
    int id();
    String name();
    String designation();
}


