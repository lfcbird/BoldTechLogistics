package com.boldtech.logistics.repository;

        import com.boldtech.logistics.entity.BusinessDocument;
        import org.springframework.data.jpa.repository.JpaRepository;

        public interface BusinessDocumentRepository extends JpaRepository<BusinessDocument, Long> {
}
