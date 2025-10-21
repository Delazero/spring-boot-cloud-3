package br.com.teste.application.rest;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/hello")
public class HelloController {

    @GetMapping
    public String getHi() {
        return "Hiii!!";
    }

    @GetMapping("/ola")
    public String getOla() {
        return "Olaa!!";
    }

}
