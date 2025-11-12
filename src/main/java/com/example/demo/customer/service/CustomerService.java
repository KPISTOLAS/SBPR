package com.example.demo.customer.service;

import com.example.demo.customer.dto.CreateCustomerRequest;
import com.example.demo.customer.dto.CustomerView;
import com.example.demo.customer.entity.Customer;
import com.example.demo.customer.entity.UserAccount;
import com.example.demo.customer.repository.CustomerRepository;
import com.example.demo.customer.repository.UserAccountRepository;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.Instant;
import java.util.HexFormat;
import java.util.List;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final UserAccountRepository userAccountRepository;

    public CustomerService(CustomerRepository customerRepository, UserAccountRepository userAccountRepository) {
        this.customerRepository = customerRepository;
        this.userAccountRepository = userAccountRepository;
    }

    @Transactional(readOnly = true)
    public List<CustomerView> findAll() {
        return customerRepository.findAll().stream()
                .map(this::toView)
                .toList();
    }

    @Transactional
    public CustomerView createCustomer(CreateCustomerRequest request) {
        userAccountRepository.findByUsername(request.username())
                .ifPresent(existing -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT,
                            "Username '%s' is already taken".formatted(request.username()));
                });

        userAccountRepository.findByEmail(request.email())
                .ifPresent(existing -> {
                    throw new ResponseStatusException(HttpStatus.CONFLICT,
                            "Email '%s' is already registered".formatted(request.email()));
                });

        UserAccount account = new UserAccount();
        account.setUsername(request.username());
        account.setEmail(request.email());
        account.setFullName(request.fullName());
        account.setGender(request.gender());
        account.setPasswordHash(hashPassword(request.password()));
        account.setDateJoined(Instant.now());

        UserAccount savedAccount = userAccountRepository.save(account);

        Customer customer = new Customer();
        customer.setUserAccount(savedAccount);
        customer.setPhone(request.phone());
        customer.setAddress(request.address());

        Customer savedCustomer = customerRepository.save(customer);
        return toView(savedCustomer);
    }

    private CustomerView toView(Customer customer) {
        UserAccount account = customer.getUserAccount();
        return new CustomerView(
                customer.getId(),
                account != null ? account.getUsername() : null,
                account != null ? account.getEmail() : null,
                account != null ? account.getFullName() : null,
                account != null ? account.getGender() : null,
                customer.getPhone(),
                customer.getAddress()
        );
    }

    private String hashPassword(String password) {
        try {
            MessageDigest digest = MessageDigest.getInstance("SHA-256");
            byte[] hash = digest.digest(password.getBytes(StandardCharsets.UTF_8));
            return HexFormat.of().formatHex(hash);
        } catch (NoSuchAlgorithmException e) {
            throw new IllegalStateException("SHA-256 algorithm not available", e);
        }
    }
}

