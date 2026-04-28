package com.boldtech.logistics.repository;

        import com.boldtech.logistics.entity.TransportOrder;
        import org.springframework.data.jpa.repository.JpaRepository;

        public interface TransportOrderRepository extends JpaRepository<TransportOrder, Long> {
}
