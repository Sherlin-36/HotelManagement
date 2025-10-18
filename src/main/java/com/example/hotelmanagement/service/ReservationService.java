package com.example.hotelmanagement.service;

import com.example.hotelmanagement.model.Reservation;
import com.example.hotelmanagement.model.Room;
import com.example.hotelmanagement.repository.ReservationRepository;
import com.example.hotelmanagement.repository.RoomRepository;
import lombok.Lombok;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

@Service
public class ReservationService {
    @Autowired
    private ReservationRepository reservationRepository;
    @Autowired
    private RoomRepository roomRepository;
    public List<Reservation> getAllReservations(){
        return reservationRepository.findAll();

    }
    public Optional<Reservation> getReservationById(Long id){
        return reservationRepository.findById(id);
    }
    public Reservation saveReservation(Reservation reservation){
        return reservationRepository.save(reservation);
    }
    public Reservation updateReservation(Long id,Reservation reservationDetails){
        return reservationRepository.findById(id).map(existing->{
            existing.setCustomerName(reservationDetails.getCustomerName());
            existing.setCheckIn(reservationDetails.getCheckIn());
            existing.setCheckout(reservationDetails.getCheckout());
            existing.setTotalPrice(reservationDetails.getTotalPrice());
            existing.setRoom(reservationDetails.getRoom());
            existing.setCustomer(reservationDetails.getCustomer());
            return reservationRepository.save(existing);
        }).orElseThrow(()->new RuntimeException("Reservation  not found"));
    }
    public void deleteReservation(Long id){
        reservationRepository.deleteById(id);
    }

}
