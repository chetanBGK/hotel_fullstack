package com.hotel.controller;

import com.hotel.dto.Response;
import com.hotel.entity.Booking;
import com.hotel.service.IBookingService;
import org.springframework.http.ResponseEntity;
import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/bookings")
public class BookingController {

    private final IBookingService iBookingService;

    public BookingController(IBookingService iBookingService) {
        this.iBookingService = iBookingService;
    }

    @PostMapping("/createbooking/{roomId}/{userId}")
    @PreAuthorize("hasAnyAuthority('USER', 'ADMIN')")
    public ResponseEntity<Response> createBooking(@PathVariable Long roomId,
                                                  @PathVariable Long userId,
                                                  @RequestBody Booking bookingRequest){
        Response response= iBookingService.saveBooking(roomId,userId,bookingRequest);
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());

    }

    @GetMapping("/getallbookings")
    @PreAuthorize("hasAnyAuthority('ADMIN')")
    public ResponseEntity<Response> getAllBookings(){
        Response response= iBookingService.getAllBookings();
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }

    @GetMapping("get-by-confirmation-code/{confirmationCode}")
    public ResponseEntity<Response> getBookingByConfirmationCode(@PathVariable String confirmationCode){
        Response response= iBookingService.findBookingByConfirmationCode(confirmationCode);
        return new
                ResponseEntity<>(response, ResponseEntity.status
                (response.getStatusCode()).build().getStatusCode());
    }

    @DeleteMapping("cancel-booking/{bookingId}")
    @PreAuthorize("hasAnyAuthority('USER','ADMIN')")
    public ResponseEntity<Response> cancelBooking(@PathVariable Long bookingId){
        Response response= iBookingService.cancelBooking(bookingId);
        return new
                ResponseEntity<>(response, ResponseEntity.status(response.getStatusCode()).build().getStatusCode());
    }
}
