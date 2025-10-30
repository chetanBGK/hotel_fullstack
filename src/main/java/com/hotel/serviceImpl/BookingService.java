package com.hotel.serviceImpl;

import com.hotel.dto.BookingDto;
import com.hotel.dto.Response;
import com.hotel.entity.Booking;
import com.hotel.entity.Room;
import com.hotel.entity.User;
import com.hotel.exception.OurException;
import com.hotel.repo.BookingRepo;
import com.hotel.repo.RoomRepo;
import com.hotel.repo.UserRepo;
import com.hotel.service.IBookingService;
import com.hotel.service.IRoomService;
import com.hotel.utils.Utils;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class BookingService implements IBookingService {

    private final BookingRepo bookingRepo;

    private final IRoomService roomService;

    private final RoomRepo roomRepo;

    private final UserRepo userRepo;

    public BookingService(BookingRepo bookingRepo, IRoomService roomService, RoomRepo roomRepo, UserRepo userRepo) {
        this.bookingRepo = bookingRepo;
        this.roomService = roomService;
        this.roomRepo = roomRepo;
        this.userRepo = userRepo;
    }

    @Override
    public Response saveBooking(Long roomId, Long userId, Booking bookingRequest) {
        Response response=new Response();
        try{
            if(bookingRequest.getCheckOutDate().isBefore(bookingRequest.getCheckInDate())){
                throw new IllegalArgumentException("Checkout date must be after checkin date");
            }

            Room room= roomRepo
                    .findById(roomId)
                    .orElseThrow(()->new OurException("Room not found with id: "+roomId));
            User user=userRepo
                    .findById(userId)
                    .orElseThrow(()->new IllegalArgumentException("User not found with id: "+userId));

            List<Booking> existingBooking=room.getBookings();

            if(!roomIsAvailable(bookingRequest,existingBooking)){
                throw new OurException("Room not available");
            }
            bookingRequest.setRoom(room);
            bookingRequest.setUser(user);
            String bookingConfirmationCode="CONF"+System.currentTimeMillis();
            bookingRequest.setBookingConfirmationCode(bookingConfirmationCode);
            bookingRepo.save(bookingRequest);
            response.setStatusCode(200);
            response.setMessage("Booking successful");
            response.setBookingConfirmationCode(bookingConfirmationCode);
        }
        catch (OurException e){
            response.setStatusCode(400);
            response.setMessage("Booking failed: " + e.getMessage());
        }
        return response;
    }

    private boolean roomIsAvailable(Booking bookingRequest, List<Booking> existingBookings) {

        return existingBookings.stream() .noneMatch(existingBooking ->
                bookingRequest.getCheckInDate().equals(existingBooking.getCheckInDate())
        ||bookingRequest.getCheckOutDate().isBefore(existingBooking.getCheckOutDate())
        ||(bookingRequest.getCheckInDate().isAfter(existingBooking.getCheckInDate()))
        && bookingRequest.getCheckInDate().isBefore(existingBooking.getCheckOutDate())
        ||(bookingRequest.getCheckInDate().isBefore(existingBooking.getCheckInDate()))
        && bookingRequest.getCheckOutDate().equals(existingBooking.getCheckOutDate())
        || (bookingRequest.getCheckInDate().isBefore(existingBooking.getCheckInDate()))
        && bookingRequest.getCheckOutDate().isAfter(existingBooking.getCheckOutDate())
        || (bookingRequest.getCheckInDate().equals(existingBooking.getCheckOutDate()))
        && bookingRequest.getCheckOutDate().equals(existingBooking.getCheckInDate())
        || (bookingRequest.getCheckInDate().equals (existingBooking.getCheckOutDate()))
        && bookingRequest.getCheckOutDate().equals(bookingRequest.getCheckInDate()));
    }

    @Override
    public Response findBookingByConfirmationCode(String confirmationCode) {

        Response response=new Response();
        try{

            Booking booking=bookingRepo
                    .findByBookingConfirmationCode(confirmationCode)
                    .orElseThrow(()->new OurException("Booking not found with confirmation code: "+confirmationCode));

            BookingDto bookingDto= Utils.mapBookingEntityToBookingDto(booking);
            response.setStatusCode(200);
            response.setMessage("Booking successful");

        }
        catch (OurException e){
            response.setStatusCode(400);
            response.setMessage("Booking failed: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getAllBookings() {

        Response response=new Response();
        try{

            List<Booking> booking=bookingRepo.findAll(Sort.by(Sort.Direction.DESC,"id"));
            List<BookingDto> bookingDtoList= Utils.mapBookingEntityListToBookingDtoList(booking);
            response.setStatusCode(200);
            response.setMessage("Booking successful");
            response.setBookingList(bookingDtoList);
        }
        catch (OurException e){
            response.setStatusCode(400);
            response.setMessage("Booking failed: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response cancelBooking(Long bookingId) {
        Response response=new Response();
        try{

            Booking booking=bookingRepo
                    .findById(bookingId)
                    .orElseThrow(()->new OurException("Booking not found with confirmation code: "+bookingId));
            bookingRepo.deleteById(bookingId);

            response.setStatusCode(200);
            response.setMessage("Booking successful");

        }
        catch (OurException e){
            response.setStatusCode(400);
            response.setMessage("Booking failed: " + e.getMessage());
        }
        return response;

    }
}
