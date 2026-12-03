package com.Activity.DemoActivity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SprintController_om {

    @GetMapping("/om")
    public String SprintActivity() {
        return "Hello this is Om";
    }
}