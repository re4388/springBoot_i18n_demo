package com.example.i18ndemo.controller;

import com.example.i18ndemo.exception.CustomException;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Locale;

@RestController
public class DemoController {

    public DemoController() {
    }

    @GetMapping("/hello")
    public String hello() {
        throw new CustomException("hello123", "mock");
    }


}
