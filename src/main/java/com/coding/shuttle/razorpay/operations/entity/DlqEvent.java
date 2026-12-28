package com.coding.shuttle.razorpay.operations.entity;

import jakarta.persistence.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.UUID;

@Entity
@Table(name = "dlq_event")
public class DlqEvent {
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    private UUID merchantID;
    @OneToOne(fetch = FetchType.LAZY)
    private WebhookEvent webhookEvent;
    @Column(length = 1000)
    private String finalError;
    @JdbcTypeCode(SqlTypes.JSON)
    @Column(nullable=false,columnDefinition = "jsonb")
    private Map<String,Object> payLoad;
    private LocalDateTime movedAt;
    private LocalDateTime replayedAt;
}
