package com.hotel.service;

import com.hotel.dto.LoginRequest;
import com.hotel.dto.Response;
import com.hotel.entity.User;

public interface IUserService {
    Response login(LoginRequest loginRequest);
    Response register(User user);
    Response getAllUsers();
    Response getUserBookingHistory(String userId);
    Response getUserById(String userId);
    Response deleteUser(String userId);
    Response getMyInfo(String email);
}
