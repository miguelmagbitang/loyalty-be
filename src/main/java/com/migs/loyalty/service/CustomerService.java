package com.migs.loyalty.service;
import com.migs.loyalty.model.Customer;
import com.migs.loyalty.repository.CustomerRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional
public class CustomerService {
    private final CustomerRepository customerRepository;
    public Customer createCustomer(Customer customer) {
        if (customer.getEmail() != null && customerRepository.findByEmail(customer.getEmail()).isPresent()) {
            throw new IllegalArgumentException("Email already registered");
        }
        if (customer.getPhone() != null && customerRepository.findByPhone(customer.getPhone()).isPresent()) {
            throw new IllegalArgumentException("Phone number already registered");
        }
        return customerRepository.save(customer);
    }
    public Customer getCustomerById(Long id) {
        return customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with id: " + id));
    }
    public Customer getCustomerByEmail(String email) {
        return customerRepository.findByEmail(email)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with email: " + email));
    }
    public Customer getCustomerByPhone(String phone) {
        return customerRepository.findByPhone(phone)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found with phone: " + phone));
    }
    public List<Customer> getAllCustomers() {
        return customerRepository.findAll();
    }
    public List<Customer> getActiveCustomers() {
        return customerRepository.findAll().stream()
                .filter(Customer::getActive)
                .toList();
    }
    public Customer updateCustomer(Long id, Customer customerDetails) {
        Customer customer = getCustomerById(id);
        if (customerDetails.getFirstName() != null) {
            customer.setFirstName(customerDetails.getFirstName());
        }
        if (customerDetails.getLastName() != null) {
            customer.setLastName(customerDetails.getLastName());
        }
        if (customerDetails.getEmail() != null && !customerDetails.getEmail().equals(customer.getEmail())) {
            if (customerRepository.findByEmail(customerDetails.getEmail()).isPresent()) {
                throw new IllegalArgumentException("Email already in use");
            }
            customer.setEmail(customerDetails.getEmail());
        }
        if (customerDetails.getPhone() != null && !customerDetails.getPhone().equals(customer.getPhone())) {
            if (customerRepository.findByPhone(customerDetails.getPhone()).isPresent()) {
                throw new IllegalArgumentException("Phone number already in use");
            }
            customer.setPhone(customerDetails.getPhone());
        }
        return customerRepository.save(customer);
    }
    public void deactivateCustomer(Long id) {
        Customer customer = getCustomerById(id);
        customer.setActive(false);
        customerRepository.save(customer);
    }
    public Customer addPointsToCustomer(Long customerId, Long points) {
        Customer customer = getCustomerById(customerId);
        customer.setPoints(customer.getPoints() + points);
        return customerRepository.save(customer);
    }
    public void deleteCustomer(Long id) {
        if (!customerRepository.existsById(id)) {
            throw new EntityNotFoundException("Customer not found with id: " + id);
        }
        customerRepository.deleteById(id);
    }
}
