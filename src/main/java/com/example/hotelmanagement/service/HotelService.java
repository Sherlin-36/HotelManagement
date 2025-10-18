package com.example.hotelmanagement.service;

import com.example.hotelmanagement.model.Hotel;
import com.example.hotelmanagement.repository.HotelRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class HotelService {
    @Autowired
    private HotelRepository hotelRepository;

    public List<Hotel> getAllHotels() {
        return hotelRepository.findAll();
    }

    public Optional<Hotel> getHotelById(Long id) {
        return hotelRepository.findById(id);
    }

    public Hotel saveHotel(Hotel hotel) {
        return hotelRepository.save(hotel);
    }

    public Hotel updateHotel(Long id, Hotel hotelDetails) {
        return hotelRepository.findById(id).map(existing->{
            existing.setName(hotelDetails.getName());
            existing.setLocation(hotelDetails.getLocation());
            return  hotelRepository.save(existing);
        }).orElseThrow(()->new RuntimeException("Hotel not found"));

    }

    public void deleteHotel(Long id) {
        hotelRepository.deleteById(id);
    }
}
