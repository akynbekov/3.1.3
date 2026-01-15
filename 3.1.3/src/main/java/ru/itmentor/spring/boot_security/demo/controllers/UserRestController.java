package ru.itmentor.spring.boot_security.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import ru.itmentor.spring.boot_security.demo.models.User;
import ru.itmentor.spring.boot_security.demo.service.UserServiceImp;
import java.util.List;

@RestController
@RequestMapping("/user")
public class UserRestController {
    private final UserServiceImp userService;

    @Autowired
    public UserRestController(UserServiceImp userService) {
        this.userService = userService;
    }

    @GetMapping
    private List<User> all(){
        return userService.findAll();
    }

    @GetMapping("/{id}")
    private User findById(@PathVariable Long id){
        return userService.findById(id);
    }
}