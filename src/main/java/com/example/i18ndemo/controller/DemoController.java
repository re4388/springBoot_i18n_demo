package com.example.i18ndemo.controller;

import com.example.i18ndemo.exception.CustomException;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class DemoController {

    public DemoController() {
    }

    @GetMapping("/hello")
    public String hello() {
        throw new CustomException("hello123", "mock");
    }


}
