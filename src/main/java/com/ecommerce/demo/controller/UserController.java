package com.ecommerce.demo.controller;

import com.ecommerce.demo.Services.UserService;
import com.ecommerce.demo.entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("/users/")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("save")
    public ResponseEntity<User> create(@RequestBody User user) {
        User saved = userService.save(user);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    @GetMapping("findAll")
    public List<User> list() {
        return userService.findAll();
    }

    @PutMapping("update/{id}")
    public ResponseEntity<User> update(
            @PathVariable("id") long id,
            @RequestBody User user) {

        User update = userService.update(user, id);
        return ResponseEntity.status(HttpStatus.CREATED).body(update);
    }

    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable("id") long id) {
        userService.delete(id);
    }

    @GetMapping("findById/{id}")
    public ResponseEntity<User> getById(@PathVariable("id") long id) {
        User userFind = userService.findById(id);
        return ResponseEntity.status(HttpStatus.OK).body(userFind);
    }
}
