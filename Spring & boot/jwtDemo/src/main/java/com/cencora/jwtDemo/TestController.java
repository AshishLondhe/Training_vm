package com.cencora.jwtDemo;

//import org.springframework.http.HttpStatus;
//import org.springframework.http.ResponseEntity;
//import org.springframework.web.bind.annotation.GetMapping;
//import org.springframework.web.bind.annotation.RequestHeader;
//import org.springframework.web.bind.annotation.RequestMapping;
//import org.springframework.web.bind.annotation.RestController;
//
//@RequestMapping("/test")
//@RestController
//public class TestController {
//    @GetMapping("/test")
//    public ResponseEntity<String> test(@RequestHeader(value = "Authorization", required = false) String token) {
//        if(token==null) {
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
//        }
//        return ResponseEntity.ok("Access granted!");
//    }
//}

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RequestMapping("/test")
@RestController
public class TestController {
    @Autowired
    private JwtUtil jwtUtil;
    @GetMapping
    public ResponseEntity<String> test(Authentication auth) {	//Spring Security injects the Authentication object from SecurityContextHolder into your controller automatically.
        if (auth == null || !auth.isAuthenticated()) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Unauthorized");
        }
        System.out.println("Authenticated user: " + auth.getName());
        return ResponseEntity.ok("Access granted!");
    }
}