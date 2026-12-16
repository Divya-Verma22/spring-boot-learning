package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController 
public class HelloController {
    // /hello -> 
    @GetMapping("/hello")
    public String hello(){
        return "<h1>hello world</h1>";
    }

    @GetMapping("/hello2")
    public String hello2(){
        return "<h1>hello world 2</h1>";
    }
}
