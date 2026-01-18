package com.hirhtik.Spring.Backend.controller;

import com.hirhtik.Spring.Backend.entity.LoginResponse;
import com.hirhtik.Spring.Backend.entity.Transsactions;
import com.hirhtik.Spring.Backend.entity.User;
import com.hirhtik.Spring.Backend.service.jwtService;
import com.hirhtik.Spring.Backend.service.userService;
import org.hibernate.Transaction;
import org.hibernate.boot.jaxb.SourceType;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@CrossOrigin(origins = "http://localhost:3000")
public class userController {

    @Autowired
    private userService service;



    @Autowired
    AuthenticationManager authenticationManager;

    @Autowired
    private jwtService JwtService;
    @GetMapping("/")
     public String home(){
        return "hello";
    }

    @PostMapping("register")
    public User register (@RequestBody User user){
        System.out.println("inside user register");
        return service.saveUser(user);

    }

    @PostMapping("setTransaction")
    public Transsactions set(@RequestBody Transsactions transsactions){
        System.out.println("inside transaction");
        return service.saveTransaction(transsactions);
    }
    @CrossOrigin
    @GetMapping("getTrans")
    public List<Transsactions> getTrans(){
        System.out.println("Inside setTrans");
        return service.setTransData();
    }

    @GetMapping("hi")
    public  String hi (){
        return "helllo";
    }

    @GetMapping("role")
    public List<User> role (){
        System.out.println("role");
        return service.getRole();
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody User user) {

        System.out.println(user.getUsername());
        System.out.println("login");
        Authentication authentication = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        user.getUsername(),
                        user.getPassword()
                )
        );
        System.out.println(authentication.isAuthenticated());
        if(authentication.isAuthenticated()){
            String token2 = JwtService.generateToken(user.getUsername());
            return   new LoginResponse(token2,user.getUsername());
        }


        else {
            return new LoginResponse("Wrong Credentials", null);
        }
    }




}
