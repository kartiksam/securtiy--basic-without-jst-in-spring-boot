package com.example.spring_security.spring_security_phase1;

import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.config.annotation.method.configuration.EnableMethodSecurity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@EnableMethodSecurity
public class firstController {


@PreAuthorize("hasRole('ADMIN')")
@GetMapping("/get")
public String hello() {
    return "Hello, Kartik! Your Spring Boot app is running successfully 🚀";
}

}
