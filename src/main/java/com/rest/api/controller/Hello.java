
package com.rest.api.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1")
public class Hello {

    @GetMapping("/hello")
    public String Welcome() {
        return "<h1> Hello Ujjval </h1> ";
    }


    @GetMapping("/login")
    public String login()
    {
        return "<h1> Hello Login Page </h1>";
    }




}
