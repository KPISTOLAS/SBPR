package com.example.demo.customer.web;

import com.example.demo.customer.dto.CreateCustomerRequest;
import com.example.demo.customer.dto.CustomerView;
import com.example.demo.customer.service.CustomerService;
import com.example.demo.order.dto.OrderView;
import com.example.demo.order.service.OrderService;
import jakarta.validation.Valid;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService customerService;
    private final OrderService orderService;

    public CustomerController(CustomerService customerService, OrderService orderService) {
        this.customerService = customerService;
        this.orderService = orderService;
    }

    @GetMapping
    public List<CustomerView> listCustomers() {
        return customerService.findAll();
    }

    @GetMapping("/{id}/orders")
    public List<OrderView> listCustomerOrders(@PathVariable Long id) {
        return orderService.findByCustomer(id);
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CustomerView createCustomer(@Valid @RequestBody CreateCustomerRequest request) {
        return customerService.createCustomer(request);
    }
}

