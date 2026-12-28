package com.coding.shuttle.razorpay.operations.entity;

import com.coding.shuttle.razorpay.common.entity.Money;
import com.coding.shuttle.razorpay.common.enums.SettlementStatus;
import jakarta.persistence.*;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "settlement")
public class Settlement {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    @Column(nullable = false)
    private UUID merchantId;
    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "amountUnits", column = @Column(name = "grossAmountUnits",nullable = false)),
            @AttributeOverride(name = "currency", column = @Column(name = "grossAmountCurrency",nullable = false))
    })
    private Money grossAmount;
    @AttributeOverrides({
            @AttributeOverride(name = "amountUnits", column = @Column(name = "FeeAmountUnits",nullable = false)),
            @AttributeOverride(name = "currency", column = @Column(name = "FeeAmountCurrency",nullable = false))
    })
    private Money feeAmount;
    @AttributeOverrides({
            @AttributeOverride(name = "amountUnits", column = @Column(name = "refundAmountUnits",nullable = false)),
            @AttributeOverride(name = "currency", column = @Column(name = "refundAmountCurrency",nullable = false))
    })
    private Money refundAmount;
    @AttributeOverrides({
            @AttributeOverride(name = "amountUnits", column = @Column(name = "gstAmountUnits",nullable = false)),
            @AttributeOverride(name = "currency", column = @Column(name = "gstAmountCurrency",nullable = false))
    })
    private Money gstAmount;
    @AttributeOverrides({
            @AttributeOverride(name = "amountUnits", column = @Column(name = "netAmountUnits",nullable = false)),
            @AttributeOverride(name = "currency", column = @Column(name = "netAmountCurrency",nullable = false))
    })
    private Money netAmount;
    @Enumerated(EnumType.STRING)
    @Column(nullable = false,length = 20)
    private SettlementStatus status;
    private String bankReference;
    private LocalDateTime processedAt;
}
