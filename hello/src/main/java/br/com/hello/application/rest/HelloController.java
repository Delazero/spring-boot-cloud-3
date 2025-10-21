package br.com.hello.application.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping()
    public String getHello() {
        return "Hello, World!";
    }

    @GetMapping("/ola")
    public String getOla() {
        return "Olá, Mundo!";
    }

}