package ru.itmentor.spring.boot_security.demo.controllers;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ru.itmentor.spring.boot_security.demo.models.User;
import ru.itmentor.spring.boot_security.demo.service.UserServiceImp;
import javax.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/admin")
public class AdminRestController {

    private final UserServiceImp userService;

    @Autowired
    public AdminRestController(UserServiceImp userService) {
        this.userService = userService;
    }

    @GetMapping()
    public List<User> adminsPage() {
        return userService.findAll();
    }

    @PostMapping("/newUser")
    public ResponseEntity<HttpStatus> createUser(@RequestBody @Valid User user) {
        userService.save(user);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @PutMapping("/{id}")
    private ResponseEntity<HttpStatus> update(@RequestBody User user, @PathVariable Long id) {
        userService.update(id, user);
        return ResponseEntity.ok(HttpStatus.OK);
    }

    @DeleteMapping("/{id}")
    private void delete(@PathVariable Long id) {
        userService.delete(id);
    }

    @GetMapping("{id}/info")
    public User userInfo(@PathVariable("id") Long id) {
        return userService.findById(id);
    }
}