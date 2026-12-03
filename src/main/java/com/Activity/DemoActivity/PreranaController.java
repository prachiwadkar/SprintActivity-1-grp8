package com.Activity.DemoActivity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PreranaController {

    @GetMapping("/prerana")
    public String hello() {
        return "hello prerana";
    }
}