package com.hex.ecom.controller;

import java.security.Principal;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.hex.ecom.model.User;
import com.hex.ecom.service.UserService;

@RestController
@RequestMapping("/api/auth")
public class AuthController {
 @Autowired
    private UserService userService;
    @GetMapping("/public/hello")
    public String sayHello(){
        return "Hello Public!!!";
    }

    @GetMapping("/user/hello")
    public String sayHelloTOUser(Principal principal){
       String username =  principal.getName();
       return "Hello Registered User--  " + username;
    }

    @GetMapping("/customer/hello")
    public String sayHelloToCustomer(Principal principal){
        return "Hello Customer!! " + principal.getName();
    }

    @GetMapping("/executive/hello")
    public String sayHelloToExecutive(Principal principal){
        return "Hello Executive!! " + principal.getName();
    }


     @GetMapping("/login")
    public User login(Principal principal){
        String username = principal.getName();
       User user = (User) userService.loadUserByUsername(username); 
        return user;
    }
}