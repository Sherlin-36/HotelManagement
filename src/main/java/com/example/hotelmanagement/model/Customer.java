package com.example.hotelmanagement.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private String name;
    private String address;
    private String identity;
    private String email;
    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
    private List<Reservation> reservations;
    @OneToMany(mappedBy = "customer",cascade = CascadeType.ALL)
    private  List<Payment> payments;

}
