package com.divij.order_inventory.service;

import com.divij.order_inventory.dto.CreateOrderRequest;
import com.divij.order_inventory.entity.*;
import com.divij.order_inventory.exception.ApiException;
import com.divij.order_inventory.repo.OrderRepo;
import com.divij.order_inventory.repo.ProductRepo;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class OrderService {

    private final OrderRepo orderRepo;
    private final ProductRepo productRepo;

    public OrderService(OrderRepo orderRepo, ProductRepo productRepo) {
        this.orderRepo = orderRepo;
        this.productRepo = productRepo;
    }

    @Transactional
    public OrderEntity createOrder(CreateOrderRequest req) {
        OrderEntity order = new OrderEntity();

        for (CreateOrderRequest.Item itemReq : req.items) {
            Product product = productRepo.findById(itemReq.productId)
                    .orElseThrow(() -> new ApiException("Product not found: " + itemReq.productId));

            if (product.getStock() < itemReq.qty) {
                throw new ApiException("Insufficient stock for productId: " + itemReq.productId);
            }

            // deduct inventory
            product.setStock(product.getStock() - itemReq.qty);

            OrderItem item = new OrderItem();
            item.setOrder(order);
            item.setProduct(product);
            item.setQty(itemReq.qty);
            item.setPriceAtPurchase(product.getPrice());

            order.getItems().add(item);
        }

        // save order + items (cascade)
        return orderRepo.save(order);
    }

    public OrderEntity getOrder(Long id) {
        return orderRepo.findById(id).orElseThrow(() -> new ApiException("Order not found"));
    }

    @Transactional
    public OrderEntity cancelOrder(Long id) {
        OrderEntity order = getOrder(id);

        if (order.getStatus() == OrderStatus.CANCELLED) {
            return order;
        }

        // restore inventory
        for (OrderItem item : order.getItems()) {
            Product p = item.getProduct();
            p.setStock(p.getStock() + item.getQty());
        }

        order.setStatus(OrderStatus.CANCELLED);
        return orderRepo.save(order);
    }
}
