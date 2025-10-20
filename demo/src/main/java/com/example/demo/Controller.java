package com.example.demo;

import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api")
public class Controller {

    @GetMapping
    public String hello(){
        return "this is th get call from demo sadar app";
    }

    @PostMapping
    public String post(@RequestBody String data){
        return "this is post call from demo sadar app and this is the data: "+data;
    }

}
