package com.example.hotelmanagement.repository;

import com.example.hotelmanagement.model.Hotel;
import jdk.jfr.Registered;
import org.springframework.data.jpa.repository.JpaRepository;
@Registered
public interface HotelRepository extends JpaRepository<Hotel,Long> {
}
