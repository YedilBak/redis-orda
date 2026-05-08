package kz.main.redis_orda.controller;

import kz.main.redis_orda.model.User;
import kz.main.redis_orda.service.UserService;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;


    @GetMapping(value = "/all")
    public List<User> getAllUsers(){
       return  userService.getAllUsers();
    }

    @PostMapping(value = "/add")
    public User addUser(@RequestBody User user){
        return userService.addUser(user);
    }

    @GetMapping(value = "/details/{id}")
    public User getUserByID(@PathVariable String id){
        return userService.getUserByID(id);
    }



}
