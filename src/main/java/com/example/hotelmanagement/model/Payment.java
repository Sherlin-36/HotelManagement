package com.example.hotelmanagement.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Payment {
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private  Long id;
    private  String method;
    private double amount;
    @ManyToOne @JoinColumn(name="customer_id")
    private Customer customer;

}
