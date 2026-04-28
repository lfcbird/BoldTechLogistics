package com.boldtech.logistics.entity;

import jakarta.persistence.*;
import java.time.LocalDateTime;

@Entity
public class BusinessDocument {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    private TransportOrder order;

    private String fileName;
    private String documentType;
    private String storagePath;
    private LocalDateTime uploadedAt = LocalDateTime.now();

    public Long getId() { return id; }
    public TransportOrder getOrder() { return order; }
    public String getFileName() { return fileName; }
    public String getDocumentType() { return documentType; }
    public String getStoragePath() { return storagePath; }
    public LocalDateTime getUploadedAt() { return uploadedAt; }

    public void setId(Long id) { this.id = id; }
    public void setOrder(TransportOrder order) { this.order = order; }
    public void setFileName(String fileName) { this.fileName = fileName; }
    public void setDocumentType(String documentType) { this.documentType = documentType; }
    public void setStoragePath(String storagePath) { this.storagePath = storagePath; }
    public void setUploadedAt(LocalDateTime uploadedAt) { this.uploadedAt = uploadedAt; }
}
