package com.boldtech.logistics.repository;

        import com.boldtech.logistics.entity.Driver;
        import org.springframework.data.jpa.repository.JpaRepository;

        public interface DriverRepository extends JpaRepository<Driver, Long> {
}
