package com.boldtech.logistics.controller;

import com.boldtech.logistics.dto.CreateDocumentRequest;
import com.boldtech.logistics.entity.BusinessDocument;
import com.boldtech.logistics.entity.TransportOrder;
import com.boldtech.logistics.repository.BusinessDocumentRepository;
import com.boldtech.logistics.repository.TransportOrderRepository;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/documents")
public class DocumentController {
    private final BusinessDocumentRepository documents;
    private final TransportOrderRepository orders;

    public DocumentController(BusinessDocumentRepository documents, TransportOrderRepository orders) {
        this.documents = documents;
        this.orders = orders;
    }

    @GetMapping
    public List<BusinessDocument> findAll() {
        return documents.findAll();
    }

    @PostMapping
    public BusinessDocument create(@RequestBody CreateDocumentRequest request) {
        BusinessDocument document = new BusinessDocument();
        if (request.orderId() != null) {
            TransportOrder order = orders.findById(request.orderId())
                    .orElseThrow(() -> new IllegalArgumentException("Order not found"));
            document.setOrder(order);
        }
        document.setFileName(request.fileName());
        document.setDocumentType(request.documentType());
        document.setStoragePath(request.storagePath());
        return documents.save(document);
    }
}
