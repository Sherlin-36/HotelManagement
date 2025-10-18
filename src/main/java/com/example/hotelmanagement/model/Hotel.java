package com.example.hotelmanagement.model;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;


import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Hotel {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String location;
    @OneToMany(mappedBy ="hotel",cascade = CascadeType.ALL)
    private List<Room> rooms;
}
