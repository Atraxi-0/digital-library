package com.atraxi.digital_library;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloWorldControler {

    @GetMapping(path = "/hello")
    public String helloWorld() {
        return "Hello World!";
    }
}
