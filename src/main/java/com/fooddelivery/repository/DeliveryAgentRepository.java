package com.fooddelivery.repository;

import com.fooddelivery.entity.DeliveryAgent;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface DeliveryAgentRepository extends JpaRepository<DeliveryAgent, Long> {
    Optional<DeliveryAgent> findByUserId(Long userId);
    List<DeliveryAgent> findByStatus(String status);
    List<DeliveryAgent> findByIsVerified(boolean isVerified);
    List<DeliveryAgent> findByStatusAndIsVerified(String status, boolean isVerified);
}
