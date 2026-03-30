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

    private final MessageSource messageSource;

    public DemoController(MessageSource messageSource) {
        this.messageSource = messageSource;
    }


    @GetMapping("/hello")
    public String hello() {
        throw new CustomException("hello123", "mock");
    }


    @GetMapping("/welcome")
    public String welcome() {
        Locale locale = LocaleContextHolder.getLocale();
        return messageSource.getMessage("welcome.message", null, locale);
    }

    @GetMapping("/test-error")
    public String triggerError(@RequestParam(required = false) String id) {
        if (id == null || id.isEmpty()) {
            throw new CustomException("error.user.notfound", "unknown");
        }
        // 模擬找不到特定 ID 的錯誤
        if ("999".equals(id)) {
          throw new CustomException("error.user.notfound", id);
        }
        return "Success for ID: " + id;
    }
}
