package com.example.demo.order.service;

import com.example.demo.customer.entity.Customer;
import com.example.demo.customer.repository.CustomerRepository;
import com.example.demo.order.dto.CreateOrderRequest;
import com.example.demo.order.dto.OrderItemView;
import com.example.demo.order.dto.OrderView;
import com.example.demo.order.entity.Order;
import com.example.demo.order.entity.OrderItem;
import com.example.demo.order.repository.OrderRepository;
import com.example.demo.product.entity.ProductVariant;
import com.example.demo.product.repository.ProductVariantRepository;
import java.math.BigDecimal;
import java.time.Instant;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;
    private final ProductVariantRepository productVariantRepository;

    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository,
                        ProductVariantRepository productVariantRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
        this.productVariantRepository = productVariantRepository;
    }

    @Transactional(readOnly = true)
    public List<OrderView> findAll() {
        return orderRepository.findAll().stream()
                .map(this::toView)
                .toList();
    }

    @Transactional(readOnly = true)
    public List<OrderView> findByCustomer(Long customerId) {
        return orderRepository.findByCustomerId(customerId).stream()
                .map(this::toView)
                .toList();
    }

    @Transactional(readOnly = true)
    public OrderView findById(Long id) {
        Order order = orderRepository.findWithDetailsById(id)
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND,
                        "Order with id %d was not found".formatted(id)));
        return toView(order);
    }

    @Transactional
    public OrderView createOrder(CreateOrderRequest request) {
        Customer customer = customerRepository.findById(request.customerId())
                .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                        "Customer with id %d was not found".formatted(request.customerId())));

        Order order = new Order();
        order.setCustomer(customer);
        order.setOrderDate(Instant.now());
        order.setStatus(request.status() != null ? request.status() : "pending");

        BigDecimal total = BigDecimal.ZERO;

        for (var itemRequest : request.items()) {
            ProductVariant variant = productVariantRepository.findById(itemRequest.productVariantId())
                    .orElseThrow(() -> new ResponseStatusException(HttpStatus.BAD_REQUEST,
                            "Product variant with id %d was not found".formatted(itemRequest.productVariantId())));

            BigDecimal unitPrice = resolveUnitPrice(variant);
            BigDecimal lineTotal = unitPrice.multiply(BigDecimal.valueOf(itemRequest.quantity()));

            OrderItem orderItem = new OrderItem();
            orderItem.setProductVariant(variant);
            orderItem.setQuantity(itemRequest.quantity());
            orderItem.setPrice(unitPrice);

            order.addItem(orderItem);
            total = total.add(lineTotal);
        }

        order.setTotalPrice(total);

        Order saved = orderRepository.save(order);
        return toView(saved);
    }

    private BigDecimal resolveUnitPrice(ProductVariant variant) {
        if (variant.getPrice() != null) {
            return variant.getPrice();
        }
        if (variant.getProduct() != null) {
            if (variant.getProduct().getSalePrice() != null) {
                return variant.getProduct().getSalePrice();
            }
            if (variant.getProduct().getOriginalPrice() != null) {
                return variant.getProduct().getOriginalPrice();
            }
        }
        throw new ResponseStatusException(HttpStatus.BAD_REQUEST,
                "Price information missing for variant %d".formatted(variant.getId()));
    }

    private OrderView toView(Order order) {
        List<OrderItemView> itemViews = order.getItems().stream()
                .map(item -> new OrderItemView(
                        item.getId(),
                        item.getProductVariant() != null ? item.getProductVariant().getId() : null,
                        item.getProductVariant() != null ? item.getProductVariant().getSku() : null,
                        item.getProductVariant() != null && item.getProductVariant().getProduct() != null
                                ? item.getProductVariant().getProduct().getTitle()
                                : null,
                        item.getQuantity(),
                        item.getPrice()
                ))
                .toList();

        return new OrderView(
                order.getId(),
                order.getCustomer() != null ? order.getCustomer().getId() : null,
                order.getCustomer() != null && order.getCustomer().getUserAccount() != null
                        ? order.getCustomer().getUserAccount().getFullName()
                        : null,
                order.getOrderDate(),
                order.getStatus(),
                order.getTotalPrice(),
                itemViews
        );
    }
}

