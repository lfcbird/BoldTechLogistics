package com.boldtech.logistics.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class Notification {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private TransportOrder order;

    private String channel;
    private String message;

    @Enumerated(EnumType.STRING)
    private NotificationStatus status = NotificationStatus.PENDING;

    private LocalDateTime sentAt;

    public Long getId() { return id; }
    public TransportOrder getOrder() { return order; }
    public String getChannel() { return channel; }
    public String getMessage() { return message; }
    public NotificationStatus getStatus() { return status; }
    public LocalDateTime getSentAt() { return sentAt; }

    public void setId(Long id) { this.id = id; }
    public void setOrder(TransportOrder order) { this.order = order; }
    public void setChannel(String channel) { this.channel = channel; }
    public void setMessage(String message) { this.message = message; }
    public void setStatus(NotificationStatus status) { this.status = status; }
    public void setSentAt(LocalDateTime sentAt) { this.sentAt = sentAt; }
}
