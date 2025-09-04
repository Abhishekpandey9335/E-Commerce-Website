package com.ap.simpleWebApp.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HomeController {
    @RequestMapping("/")
    //@ResponseBody
    public String greet(){
        System.out.println("I am Here");
        return "hey Abhishek";
    }
    @RequestMapping("/about")
    public String about(){
        return "we don't teach , we Educate!!" ;
    }
}
