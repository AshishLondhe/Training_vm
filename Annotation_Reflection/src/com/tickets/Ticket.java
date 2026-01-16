package com.tickets;

import java.time.LocalDate;
@Developer(id=101,name="AShish",designation="backend developer")
@Tester(id=111,name="jhon",designation="Tester")
public class Ticket {
    private int id;
    private String issue;
    private LocalDate raisedon;
    public void raised(){
        System.out.println("Ticket raised ....");
    }

}
