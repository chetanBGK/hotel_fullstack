package com.hotel.utils;

import com.hotel.dto.BookingDto;
import com.hotel.dto.RoomDto;
import com.hotel.dto.UserDto;
import com.hotel.entity.Booking;
import com.hotel.entity.Room;
import com.hotel.entity.User;

import java.util.List;
import java.util.stream.Collectors;

public class Utils {

    public static UserDto mapUserEntityToDto(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setRole(user.getRole());
        userDto.setPhoneNumber(user.getPhoneNumber());
        return userDto;
    }
    public static RoomDto mapRoomEntityToRoomDto(Room room) {
        RoomDto roomDto = new RoomDto();
        roomDto.setId(room.getId());
        roomDto.setRoomDescription(room.getRoomDescription());
        roomDto.setRoomPhotoUrl(room.getRoomPhotoUrl());
        roomDto.setRoomPrice(room.getRoomPrice());

        return roomDto;
    }

    public static BookingDto mapBookingEntityToBookingDto(Booking booking) {
        BookingDto bookingDto = new BookingDto();
        bookingDto.setId(booking.getId());
        bookingDto.setCheckInDate(booking.getCheckInDate());
        bookingDto.setCheckOutDate(booking.getCheckOutDate());
        bookingDto.setNumberOfGuests(booking.getNumberOfGuests());
        bookingDto.setBookingConfirmationCode(booking.getBookingConfirmationCode());
        bookingDto.setNumberOfAdults(booking.getNumberOfAdults());
        bookingDto.setNumberOfChild(booking.getNumberOfChild());
        return bookingDto;
    }

    public static RoomDto mapRoomEntityToRoomDtoPlusBookings(Room room) {
        RoomDto roomDto = new RoomDto();
        roomDto.setId(room.getId());
        roomDto.setRoomDescription(room.getRoomDescription());
        roomDto.setRoomPhotoUrl(room.getRoomPhotoUrl());
        roomDto.setRoomPrice(room.getRoomPrice());

        if(room.getBookings()!=null)
        {
            roomDto.setBooking(room.getBookings().stream()
                    .map(Utils::mapBookingEntityToBookingDto)
                    .collect(Collectors.toList()));
        }
        return roomDto;
    }
    public static UserDto mapUserEntityToDtoPlusUserBookingsAndRoom(User user) {
        UserDto userDto = new UserDto();
        userDto.setId(user.getId());
        userDto.setName(user.getName());
        userDto.setEmail(user.getEmail());
        userDto.setRole(user.getRole());
        userDto.setPhoneNumber(user.getPhoneNumber());

        if(!user.getBookings().isEmpty()){

            userDto
                    .setBookings(user.getBookings().stream()
                            .map(booking ->
                                    mapBookingEntityToDtoPlusBookedRoom(booking,false))
                            .collect(Collectors.toList()));

        }
        return userDto;
    }

    public static BookingDto
    mapBookingEntityToDtoPlusBookedRoom(Booking booking, boolean mapUser) {
        BookingDto bookingDto = new BookingDto();
        bookingDto.setId(booking.getId());
        bookingDto.setCheckInDate(booking.getCheckInDate());
        bookingDto.setCheckOutDate(booking.getCheckOutDate());
        bookingDto.setNumberOfGuests(booking.getNumberOfGuests());
        bookingDto.setBookingConfirmationCode(booking.getBookingConfirmationCode());
        bookingDto.setNumberOfAdults(booking.getNumberOfAdults());
        bookingDto.setNumberOfChild(booking.getNumberOfChild());
        if (mapUser) {
            bookingDto.setUserDto(Utils.mapUserEntityToDto(booking.getUser()));
        }

        if (booking.getRoom() != null) {
            RoomDto roomDto = new RoomDto();
            roomDto.setId(booking.getRoom().getId());
            roomDto.setRoomDescription(booking.getRoom().getRoomDescription());
            roomDto.setRoomPhotoUrl(booking.getRoom().getRoomPhotoUrl());
            roomDto.setRoomPrice(booking.getRoom().getRoomPrice());
            bookingDto.setRoomDto(roomDto);
        }
        return bookingDto;

    }



   public static List<RoomDto> mapRoomListEntityToRoomListDto(List<Room> rooms) {
        return rooms.stream()
                .map(Utils::mapRoomEntityToRoomDto)
                .collect(Collectors.toList());
    }

    public  static List<UserDto> mapUserEntityListToUserDtoList(List<User> users){
        return users.stream()
                .map(Utils::mapUserEntityToDto)
                .collect(Collectors.toList());
    }

    public static List<BookingDto> mapBookingEntityListToBookingDtoList(List<Booking> bookings){
        return bookings.stream()
                .map(Utils::mapBookingEntityToBookingDto)
                .collect(Collectors.toList());
    }
}
