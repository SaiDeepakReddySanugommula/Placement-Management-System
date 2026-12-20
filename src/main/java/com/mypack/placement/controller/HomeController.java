package com.mypack.placement.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

@RestController

public class HomeController {
    @RequestMapping("/")
    public String greet(){
        return "Welcome  to Placement Portal";

    }
    @RequestMapping("/about")
    public String about(){
        return "Built by Sai Deepak";
    }
}
