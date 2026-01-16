package org.cencora;

import jakarta.enterprise.context.ApplicationScoped;

import java.time.LocalDateTime;

@ApplicationScoped
public class DateTimeService {
    public String dateTimee() {
        return LocalDateTime.now().toString();
    }
}
