package com.hotel.service;

import com.hotel.dto.Response;
import com.hotel.entity.Booking;

public interface IBookingService {
    // Define booking-related methods here
    Response saveBooking(Long roomId, Long userId, Booking bookingRequest);
    Response findBookingByConfirmationCode(String confirmationCode);
    Response getAllBookings();
    Response cancelBooking(Long bookingId);
}
