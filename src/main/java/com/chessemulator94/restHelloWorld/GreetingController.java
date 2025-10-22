package com.chessemulator94.restHelloWorld;

import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.atomic.AtomicLong;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class GreetingController {
    
    private AtomicLong idCounter = new AtomicLong();

    @GetMapping("/greetings")
    public Greeting greetUser(@RequestParam(value = "username", defaultValue = "world") String user){
        Greeting helloGreeting = new Greeting(idCounter.incrementAndGet(),"Hello " + user);
        return helloGreeting;
    }

    @GetMapping("/error")
    public String getErrorMessage(String errorProvided) {
        return "Bad!!!" + errorProvided;
    }

    @GetMapping("/")
    public String getHomePage() {
        return new String("HOME");
    }
    
    
    

}
