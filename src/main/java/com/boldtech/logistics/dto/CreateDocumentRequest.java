package com.boldtech.logistics.dto;

public record CreateDocumentRequest(
        Long orderId,
        String fileName,
        String documentType,
        String storagePath
) {}
