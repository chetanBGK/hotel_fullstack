package com.hotel.service;

import com.hotel.dto.Response;
import org.springframework.web.multipart.MultipartFile;

import java.lang.module.ResolutionException;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

public interface IRoomService {
    Response addNewRoom(MultipartFile photo, String roomType, BigDecimal roomPrice, String roomDescription);

    List<String> getAllRoomTypes();

    Response getAllRooms();
    Response deleteRoom(Long roomId);
    Response updateRoom(Long roomId,String roomType,String description, BigDecimal roomPrice, MultipartFile photo) ;

    Response getRoomById(Long roomId);

    Response getAvailableRoomyByDateAndType(LocalDate checkInDate, LocalDate checkOutDate, String roomType);

    Response getAllAvailableRooms();
}
