package com.Activity.DemoActivity;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SprintControllerActivity {
    @GetMapping("/demo")
    public String SprintActivity (){
        return "Hello this is Prachi..";
    }

}
