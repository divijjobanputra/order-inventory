package com.divij.order_inventory.repo;

import com.divij.order_inventory.entity.OrderEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<OrderEntity, Long> {}
