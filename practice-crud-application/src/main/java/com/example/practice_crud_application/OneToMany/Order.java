package com.example.practice_crud_application.OneToMany;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Order {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long orderId;
    private Integer orderQuantity;
// many side
    @ManyToOne
    @JoinColumn(name = "productId")
    private Product product;
}
