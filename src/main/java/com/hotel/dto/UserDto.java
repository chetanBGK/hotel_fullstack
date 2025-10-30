package com.hotel.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.hotel.entity.Booking;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class UserDto {
    private Long id;
    private String name;
    private String email;
    private String phoneNumber;
    private String role;
    private List<BookingDto> bookings=new ArrayList<>();
}
