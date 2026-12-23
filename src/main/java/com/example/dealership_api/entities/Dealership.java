package com.example.dealership_api.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "dealerships")
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Dealership {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "dealership_id")
    private Integer dealershipId;

    private String name;
    private String address;
    private String phone;
}