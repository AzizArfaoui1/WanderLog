package com.wanderlog.api.Controllers;

import com.wanderlog.api.Domain.User;
import com.wanderlog.api.ServicesImpl.UserServiceImpl;
import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import tools.jackson.databind.deser.jdk.RadixDeserializerFactory;

import java.util.List;


@RestController
@AllArgsConstructor
@RequestMapping("/users")
public class UserController {

    private UserServiceImpl userService;
    @PostMapping("/add")
    public User addUser(@RequestBody User user){
        return userService.addUser(user);
    }

    @GetMapping("/{id}")
    public User retrieveUser(@PathVariable("id") Long userId){
        return userService.retrieveUser(userId);
    }

    @GetMapping()
    public List<User> getUsers(){
        return userService.retrieveAllUsers();
    }

    @PutMapping("/{id}")
    public User updateUser(
            @PathVariable Long id,
            @RequestBody User user) {
        user.setId(id);
        return userService.modifyUser(user);
    }

}