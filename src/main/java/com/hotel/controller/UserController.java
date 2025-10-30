package com.hotel.controller;

import com.hotel.dto.Response;
import com.hotel.service.IUserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")
public class UserController {

    @Autowired
    private IUserService iUserService;

    @GetMapping("/all")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<Response> getAllUsers(){
        Response response= iUserService.getAllUsers();
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @GetMapping("getbyid/{id}")
    public ResponseEntity<Response> getUserById(@PathVariable String id){
        Response response= iUserService.getUserById(id);
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<Response> deleteUser(@PathVariable String id){
        Response response= iUserService.deleteUser(id);
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @GetMapping("getloggedinuser")
    public ResponseEntity<Response> getMyInfo(){
        Authentication authentication = SecurityContextHolder.getContext().getAuthentication();
        String email = authentication.getName();
        Response response= iUserService.getMyInfo(email);
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @GetMapping("userbookinghistory/{id}")
    public ResponseEntity<Response> getUserBookingHistory(@PathVariable String userId){
        Response response= iUserService.getUserBookingHistory(userId);
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }


}
