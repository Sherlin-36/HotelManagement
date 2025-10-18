package com.example.hotelmanagement.controller;

import com.example.hotelmanagement.model.Room;
import com.example.hotelmanagement.service.RoomService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/Rooms")
@CrossOrigin("*")
public class RoomController {
    private final RoomService roomService;
    public RoomController(RoomService roomService){
        this.roomService=roomService;
    }
    @GetMapping
    public List<Room> getAllRoom(){
        return roomService.getAllRooms();
    }
    @GetMapping("/{id}")
    public Room getRoomById(@PathVariable Long id){
        return roomService.getRoomById(id).orElseThrow(()->new RuntimeException("Room not found"));

    }
    @PostMapping
    public Room createRoom(@RequestBody Room room){
        return roomService.saveRome(room);
    }
    @PutMapping("/{id}")
    public Room updateRoom(@PathVariable Long id,@RequestBody Room room){
        return roomService.updateRoom(id,room);
    }
    @DeleteMapping("/{id}")
    public void deleteRoom(@PathVariable Long id){
        roomService.deleteRoom(id);
    }
}
