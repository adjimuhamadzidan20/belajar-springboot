package com.bookstore.belajar_springboot;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SampleController {
    @GetMapping
    public String hello() {
        return "Hello, pertama kali belajar spring boot..";
    }
}
