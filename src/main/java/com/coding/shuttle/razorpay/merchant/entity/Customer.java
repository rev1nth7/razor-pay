package com.coding.shuttle.razorpay.merchant.entity;

import jakarta.persistence.*;

import java.time.LocalDate;
import java.util.UUID;

@Entity
@Table(name = "customer")
public class Customer {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY,optional = false)
    @JoinColumn(name = "merchant_id",nullable = false)
    private  Merchant merchant;
    @Column(length = 200)
    private String name;
    @Column(length = 200)
    private String email;
    private String contactNumber;
    private LocalDate deletedAt;
}
