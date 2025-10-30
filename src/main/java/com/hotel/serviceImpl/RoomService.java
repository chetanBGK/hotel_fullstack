package com.hotel.serviceImpl;

import com.hotel.dto.Response;
import com.hotel.dto.RoomDto;
import com.hotel.entity.Room;
import com.hotel.repo.BookingRepo;
import com.hotel.repo.RoomRepo;
import com.hotel.service.IRoomService;
import com.hotel.utils.Utils;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;

@Service
public class RoomService implements IRoomService {

    private final RoomRepo roomRepo;
    private final BookingRepo bookingRepo;

    public RoomService(RoomRepo roomRepo, BookingRepo bookingRepo) {
        this.roomRepo = roomRepo;
        this.bookingRepo = bookingRepo;
    }

    @Override
    public Response addNewRoom(MultipartFile photo, String roomType, BigDecimal roomPrice, String roomDescription) {
        Response response = new Response();
        try{
            Room room = new Room();
            room.setRoomType(roomType);
            room.setRoomPrice(roomPrice);
            room.setRoomDescription(roomDescription);
            room.setRoomPhotoUrl(photo.getOriginalFilename());
            Room savedRoom=roomRepo.save(room);
            RoomDto roomDto= Utils.mapRoomEntityToRoomDto(savedRoom);
            response.setStatusCode(201);
            response.setMessage("Room added successfully");
            response.setRoom(roomDto);

        }
        catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return response;
    }

    @Override
    public List<String> getAllRoomTypes() {
        return null;
    }

    @Override
    public Response getAllRooms() {
        Response response = new Response();
        try {
            List<Room> roomList = roomRepo.findAll(Sort.by(Sort.Direction.DESC, "id"));
            List<RoomDto> roomDtos = Utils.mapRoomListEntityToRoomListDto(roomList);

            response.setStatusCode(200);
            response.setMessage("Rooms fetched successfully");


        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response deleteRoom(Long roomId) {
        Response response=new Response();
        try{
            roomRepo.findById(roomId)
                    .orElseThrow(()->new Exception("Room not found"));
            roomRepo.deleteById(roomId);
            response.setStatusCode(200);
            response.setMessage("Room deleted successfully");

        }
        catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response updateRoom(Long roomId, String roomType,String description, BigDecimal roomPrice, MultipartFile photo) {
        Response response=new Response();
        try {
            Room room = roomRepo.findById(roomId)
                    .orElseThrow(() -> new Exception("Room not found"));
            room.setRoomType(roomType);
            room.setRoomPrice(roomPrice);
            room.setRoomDescription(description);
            if(photo!=null){
                room.setRoomPhotoUrl(photo.getOriginalFilename());
            }
            Room updatedRoom = roomRepo.save(room);
            RoomDto roomDto = Utils.mapRoomEntityToRoomDto(updatedRoom);
            response.setStatusCode(200);
            response.setMessage("Room updated successfully");
            response.setRoom(roomDto);

        } catch (Exception e) {
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return response;
    }

    @Override
    public Response getRoomById(Long roomId) {
        Response response=new Response();
        try{
            Room room=roomRepo.findById(roomId)
                    .orElseThrow(()->new Exception("Room not found"));
            RoomDto roomDto= Utils.mapRoomEntityToRoomDtoPlusBookings(room);
            response.setStatusCode(200);
            response.setRoom(roomDto);
            response.setMessage("Successful");

            return response;
        }
        catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Response getAvailableRoomyByDateAndType(LocalDate checkInDate, LocalDate checkOutDate, String roomType) {
        Response response=new Response();
        try{
            List<Room> availableRooms=roomRepo
                    .findAvailableRoomsByDatesAndTypes(checkInDate,checkOutDate,roomType);

            List<RoomDto> roomDtos=Utils.mapRoomListEntityToRoomListDto(availableRooms);
            response.setStatusCode(200);
            response.setRoomList(roomDtos);
            response.setMessage("Successful");

            return response;
        }
        catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return null;
    }

    @Override
    public Response getAllAvailableRooms() {
        Response response=new Response();
        try{
            List<Room> roomList=roomRepo
                    .getAllAvailableRooms();

            List<RoomDto> roomDtos=Utils.mapRoomListEntityToRoomListDto(roomList);
            response.setStatusCode(200);
            response.setRoomList(roomDtos);
            response.setMessage("Successful");

            return response;
        }
        catch (Exception e){
            response.setStatusCode(500);
            response.setMessage("Internal server error: " + e.getMessage());
        }
        return null;
    }
}
