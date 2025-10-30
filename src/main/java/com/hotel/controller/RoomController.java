package com.hotel.controller;

import com.hotel.dto.Response;
import com.hotel.service.IBookingService;
import com.hotel.service.IRoomService;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/rooms")
public class RoomController {

    private final IRoomService iRoomService;

    private final IBookingService iBookingService;

    public RoomController(IRoomService iRoomService, IBookingService iBookingService) {
        this.iRoomService = iRoomService;
        this.iBookingService = iBookingService;
    }

    @PostMapping("/addroom")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<Response> addRoom(
            @RequestParam (value = "photo", required = false) MultipartFile photo,
            @RequestParam String roomType,
            @RequestParam BigDecimal roomPrice,
            @RequestParam String roomDescription
    ){
        Response response= iRoomService.addNewRoom(photo,roomType,roomPrice,roomDescription);

        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @GetMapping("/getall")
    public ResponseEntity<Response> getAllRooms(){
        Response response= iRoomService.getAllRooms();
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @GetMapping("/roomtypes")
    public List<String> getAllRoomTypes(){
        return iRoomService.getAllRoomTypes();

    }

    @GetMapping("/roombyid/{id}")
    public ResponseEntity<Response> getRoomById(@PathVariable Long id){
        Response response= iRoomService.getRoomById(id);
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @GetMapping("/allavailablerooms")
    public ResponseEntity<Response> getAllAvailableRooms(){
        Response response= iRoomService.getAllAvailableRooms();
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @GetMapping("/available-room-by-date-type")
    public ResponseEntity<Response> getAvailableRoomByDateAndType(
            @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate checkInDate,
            @RequestParam @DateTimeFormat(iso=DateTimeFormat.ISO.DATE) LocalDate checkOutDate,
            @RequestParam String roomType
    ){
        Response response= iRoomService.getAvailableRoomyByDateAndType(
                checkInDate,
                checkOutDate,
                roomType
        );
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @PutMapping("/updateroom/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<Response> updateRoom(
            @PathVariable Long roomId,
            @RequestParam String roomType,
            @RequestParam String description,
            @RequestParam BigDecimal roomPrice,
            @RequestParam (value = "photo", required = false) MultipartFile photo
    ){
        Response response= iRoomService.updateRoom(
                roomId,
                roomType,
                description,
                roomPrice,
                photo
        );
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @DeleteMapping("/deleteroom/{id}")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<Response> deleteRoom(@PathVariable Long roomId){
        Response response= iRoomService.deleteRoom(roomId);
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }
}
