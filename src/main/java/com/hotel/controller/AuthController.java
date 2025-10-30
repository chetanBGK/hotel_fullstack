package com.hotel.controller;

import com.hotel.dto.LoginRequest;
import com.hotel.dto.Response;
import com.hotel.entity.User;
import com.hotel.service.IUserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
public class AuthController {

    private final IUserService iUserService;

    public AuthController(IUserService iUserService) {
        this.iUserService = iUserService;
    }

    @PostMapping("/register")
    public ResponseEntity<Response> register(@RequestBody User user)
    {
        Response response= iUserService.register(user);
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @PostMapping("login")
    public ResponseEntity<Response> login(@RequestBody LoginRequest loginRequest)
    {
        Response response= iUserService.login(loginRequest);
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }
}
