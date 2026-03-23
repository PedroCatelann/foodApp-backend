package com.foodapp.delivery.domain;

import com.foodapp.shared.domain.BaseEntity;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Entity
@Table(name = "deliveries", indexes = {
    @Index(name = "idx_delivery_order", columnList = "order_id")
})
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Delivery extends BaseEntity {
    
    @Column(nullable = false)
    private UUID orderId;
    
    private UUID driverId; // null até ser atribuído
    
    private String address;
    
    private String status; // PENDING, IN_TRANSIT, DELIVERED, FAILED
}

