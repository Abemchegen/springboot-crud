package com.job.Controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.job.DTO.Request.LoginRequest;
import com.job.DTO.Request.RegisterRequest;
import com.job.DTO.Response.LoginResponse;
import com.job.DTO.Response.RegisterResponse;
import com.job.DTO.Response.UserInfo;
import com.job.Service.UserService;

import jakarta.validation.Valid;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

@RestController
@RequestMapping("users")
public class UserController {

    private final UserService userService;

    public UserController(UserService userService) {
        this.userService = userService;
    }

    @PostMapping("/public")
    public ResponseEntity<RegisterResponse> addUser(@Valid @RequestBody RegisterRequest req) {

        RegisterResponse response = userService.addUser(req);
        return ResponseEntity.ok().body(response);
    }

    @PostMapping("/public/login")
    public ResponseEntity<LoginResponse> login(@RequestBody LoginRequest req) {
        LoginResponse response = userService.login(req);
        return ResponseEntity.ok().body(response);
    }

    @GetMapping("{id}")
    public ResponseEntity<UserInfo> getUser(@RequestParam Long id) {
        UserInfo userInfo = userService.getUser(id);
        return ResponseEntity.ok().body(userInfo);
    }

}
