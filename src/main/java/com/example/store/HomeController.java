package com.example.store;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
//class
public class HomeController {
    //method
    @RequestMapping("/") //when we send a req to root of our website we want this method to be called
    public String index() {
        return "index.html";
    }

}
