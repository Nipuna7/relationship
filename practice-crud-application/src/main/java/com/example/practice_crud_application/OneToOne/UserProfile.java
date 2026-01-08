package com.example.practice_crud_application.OneToOne;

import jakarta.persistence.*;
import jakarta.transaction.Transactional;
import lombok.Data;

@Data
@Entity
public class UserProfile {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long userId;
    private String username;
    private String email;

    @OneToOne
    @JoinColumn(name = "addressId")
    private Address address;
}
