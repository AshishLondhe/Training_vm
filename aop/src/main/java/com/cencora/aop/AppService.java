package com.cencora.aop;

import org.springframework.stereotype.Service;

@Service
public class AppService {
    public String serve(){
        return "Served";
    }
}
