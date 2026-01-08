package com.example.practice_crud_application.OneToOne;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Address {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long addressId;
    private String lane;
    private String zipCode;

    @OneToOne(mappedBy = "address", cascade = CascadeType.ALL,orphanRemoval = true)
    private UserProfile userProfile;
}
