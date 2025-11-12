package com.example.demo.order.repository;

import com.example.demo.order.entity.Order;
import java.util.List;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Override
    @EntityGraph(attributePaths = {"customer", "customer.userAccount", "items", "items.productVariant", "items.productVariant.product"})
    List<Order> findAll();

    @EntityGraph(attributePaths = {"customer", "customer.userAccount", "items", "items.productVariant", "items.productVariant.product"})
    List<Order> findByCustomerId(Long customerId);

    @EntityGraph(attributePaths = {"customer", "customer.userAccount", "items", "items.productVariant", "items.productVariant.product"})
    java.util.Optional<Order> findWithDetailsById(Long id);
}

