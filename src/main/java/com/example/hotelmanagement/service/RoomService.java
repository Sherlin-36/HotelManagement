package com.example.hotelmanagement.service;

import com.example.hotelmanagement.model.Room;
//import com.example.hotelmanagement.repository.HotelRepository;
import com.example.hotelmanagement.repository.RoomRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class RoomService {
    @Autowired
    private RoomRepository roomRepository;
    public List<Room> getAllRooms(){
        return roomRepository.findAll();
    }
    public Optional<Room> getRoomById(Long id){
        return roomRepository.findById(id);
    }
    public Room saveRome(Room room){
        return roomRepository.save(room);
    }
    public Room updateRoom(Long id,Room roomDetails){
        return roomRepository.findById(id).map(existing->{
            existing.setNumber(roomDetails.getNumber());
            existing.setType(roomDetails.getType());
            existing.setPricePerNight(roomDetails.getPricePerNight());
            return roomRepository.save(existing);
        }).orElseThrow(()->new RuntimeException("Room not found"));

    }
    public void deleteRoom(Long id){
        roomRepository.deleteById(id);
    }
}
