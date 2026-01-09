package ru.kata.spring.boot_security.demo.controller;

import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.kata.spring.boot_security.demo.model.UserEntity;

@RestController
@RequestMapping("/user/api")
public class UserRestController {

    @GetMapping("/me")
    public UserEntity me(@AuthenticationPrincipal UserEntity user) {
        return user;
    }
}
