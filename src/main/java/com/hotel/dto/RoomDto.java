package com.hotel.dto;

import com.fasterxml.jackson.annotation.JsonInclude;
import com.hotel.entity.Booking;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.math.BigInteger;
import java.util.ArrayList;
import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
@JsonInclude(JsonInclude.Include.NON_NULL)
public class RoomDto {
    private Long id;
    private String roomType;
    private String roomDescription;
    private String roomPhotoUrl;
    private BigDecimal roomPrice;
    private List<BookingDto> booking=new ArrayList<>();
}
