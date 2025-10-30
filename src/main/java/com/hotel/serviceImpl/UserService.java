package com.hotel.serviceImpl;

import com.hotel.dto.LoginRequest;
import com.hotel.dto.Response;
import com.hotel.dto.UserDto;
import com.hotel.entity.User;
import com.hotel.exception.OurException;
import com.hotel.repo.UserRepo;
import com.hotel.service.IUserService;
import com.hotel.utils.JWTUtils;
import com.hotel.utils.Utils;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService implements IUserService {

    private final UserRepo userRepo;

    private final PasswordEncoder passwordEncoder;
    private final JWTUtils jwtUtils;
    private final AuthenticationManager authenticationManager;

    public UserService(UserRepo userRepo, PasswordEncoder passwordEncoder, JWTUtils jwtUtils, AuthenticationManager authenticationManager) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.jwtUtils = jwtUtils;
        this.authenticationManager = authenticationManager;
    }

    @Override
    public Response login(LoginRequest loginRequest) {
        Response response = new Response();
        try{
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(
                            loginRequest.getEmail(), loginRequest.getPassword()
                    )
            );
            var user = userRepo.findByEmail(loginRequest.getEmail());
//                    .orElseThrow(() -> new OurException("User not found"));
            var token = jwtUtils.generateToken(user);
//            UserDto userDto = Utils.mapUserEntityToDto(user);
            response.setStatusCode(200);
            response.setMessage("Login successful");
            response.setToken(token);
            response.setRole(user.getRole());
            response.setExpirationTime("24 hours");

            return response;
        }
        catch (OurException e){
            response.setStatusCode(400);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        catch (Exception e){
            response.setStatusCode(400);
            response.setMessage("Invalid email or password");
        }
        return response;
    }

    @Override
    public Response register(User user) {
        Response response = new Response();
        try{
            if(user.getRole().isBlank())
            {
                user.setRole("USER");
            }
            if(userRepo.existsByEmail(user.getEmail()))
            {
                throw new OurException("User with email " + user.getEmail() + " already exists");
            }
            user.setPassword(passwordEncoder.encode(user.getPassword()));
            User savedUser = userRepo.save(user);
            UserDto userDto = Utils.mapUserEntityToDto(savedUser);
            response.setStatusCode(200);
            response.setUser(userDto);
            return response;
        }
        catch (OurException e){
            response.setStatusCode(400);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getAllUsers() {
        Response response = new Response();
        try{
            List<User> users = userRepo.findAll();
            List<UserDto> userDtos = Utils.mapUserEntityListToUserDtoList(users);
            response.setStatusCode(200);
            response.setUserList(userDtos);
            response.setMessage("Successful");
        }
        catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getUserBookingHistory(String userId) {
        Response response=new Response();
        try{
            User user=userRepo.findById(Long.valueOf(userId))
                    .orElseThrow(()->new OurException("User not found"));
            UserDto userDto= Utils.mapUserEntityToDtoPlusUserBookingsAndRoom(user);
            response.setStatusCode(200);
            response.setUser(userDto);
            response.setMessage("Successful");
            return response;
        }
        catch (OurException e){
            response.setStatusCode(400);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getUserById(String userId) {
        Response response=new Response();
        try{
            User user=userRepo.findById(Long.valueOf(userId))
                    .orElseThrow(()->new OurException("User not found"));
            UserDto userDto= Utils.mapUserEntityToDto(user);
            response.setStatusCode(200);
            response.setUser(userDto);
            response.setMessage("Successful");

        }
        catch (OurException e){
            response.setStatusCode(400);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Response deleteUser(String userId) {
        Response response=new Response();
        try{
            userRepo.findById(Long.valueOf(userId))
                    .orElseThrow(()->new OurException("User not found"));
            userRepo.deleteById(Long.valueOf(userId));
            response.setStatusCode(200);
            response.setMessage("User deleted successfully");

        }
        catch (OurException e){
            response.setStatusCode(400);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getMyInfo(String email) {
        Response response=new Response();
        try{
            User user=userRepo.findByEmail(email);
            if(user==null)
            {
                throw new OurException("User not found");
            }
            UserDto userDto= Utils.mapUserEntityToDto(user);
            response.setStatusCode(200);
            response.setUser(userDto);
            response.setMessage("Successful");
            return response;
        }
        catch (OurException e){
            response.setStatusCode(400);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }

        return null;
    }
}
