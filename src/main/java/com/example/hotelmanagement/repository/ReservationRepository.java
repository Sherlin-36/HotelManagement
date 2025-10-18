package com.example.hotelmanagement.repository;

import com.example.hotelmanagement.model.Reservation;
import com.example.hotelmanagement.model.Room;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.time.LocalDate;
import java.util.List;
@Repository
public interface ReservationRepository extends JpaRepository<Reservation ,Long> {
    @Query("SELECT r FROM Reservation r WHERE r.room = :room AND " +
            "(:checkIn < r.checkout AND :checkout > r.checkIn)")
    List<Reservation> findOverlapping(
            @Param("room") Room room,
            @Param("checkIn") LocalDate checkIn,
            @Param("checkout") LocalDate checkout
    );
}
