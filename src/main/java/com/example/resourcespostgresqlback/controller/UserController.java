package com.example.resourcespostgresqlback.controller;

import com.example.resourcespostgresqlback.entity.User;
import com.example.resourcespostgresqlback.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@CrossOrigin(origins = "http://localhost:4200")
@RestController
@RequestMapping("api/v1/users")
public class UserController {

  @Autowired
  private UserService userService;

  @PostMapping()
  public User createUser(@RequestBody User user) {
    return userService.createUser(user);
  }

}
