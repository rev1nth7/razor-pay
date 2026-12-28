package com.coding.shuttle.razorpay.vault.entity;

import jakarta.persistence.*;
import org.springframework.context.annotation.EnableMBeanExport;

import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "vault_card")
public class VaultCard {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;

    @Column(nullable = false,length=6)
    private String bin;

    @Column(nullable = false,length=4)
    private byte[] encryptedPan;

    @Column(nullable = false)
    private byte[] encryptedDek;
    @Column(nullable = false)
    private String brand;
    @Column(nullable = false)
    private String expitryMonth;
    @Column(nullable = false)
    private String expitryYear;
    @Column(nullable = false)
    private String cardHolderName;

    private LocalDateTime deletedAt;

}
