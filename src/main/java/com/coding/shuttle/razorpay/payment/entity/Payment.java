package com.coding.shuttle.razorpay.payment.entity;


import com.coding.shuttle.razorpay.common.entity.Money;
import com.coding.shuttle.razorpay.common.enums.PaymentMethod;
import com.coding.shuttle.razorpay.common.enums.PaymentStatus;
import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "payment")
public class Payment {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @ManyToOne(fetch = FetchType.LAZY, cascade = CascadeType.ALL)
    @JoinColumn(name="order_id", nullable=false)
    private OrderRecord order;
    @Column(nullable=false)
    private UUID merchantId;
    @Embedded
    private Money amount;
    @Column(nullable=false,length=100)
    private String idempotencyKey;
    @Enumerated(EnumType.STRING)
    @Column(nullable=false,length=30)
    private PaymentStatus status;
    @Column(nullable=false)
    private PaymentMethod method;
    @Column(name="method_details", columnDefinition = "jsonb")
    private Map<String,Object> methodDetails;
    @Column(length=100)
    private String bankReference;
    @Column(length=100)
    private String errorCode;
    @Column(length=255)
    private String errorDescription;
    private LocalDateTime authorizedAt;
    private LocalDateTime capturedAt;
    private LocalDateTime failedAt;
    private LocalDateTime refundedAt;
    private LocalDateTime settledAt;

}
