package com.migs.loyalty.service;
import com.migs.loyalty.model.PointTransaction;
import com.migs.loyalty.model.Customer;
import com.migs.loyalty.repository.PointTransactionRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.LocalDateTime;
import java.util.List;
@Service
@RequiredArgsConstructor
@Transactional
public class PointTransactionService {
    private final PointTransactionRepository pointTransactionRepository;
    private final CustomerService customerService;

    public PointTransaction createPointTransaction(Long customerId, Long points) {
        Customer customer = customerService.getCustomerById(customerId);
        PointTransaction transaction = PointTransaction.builder()
                .customer(customer)
                .points(points)
                .approved(false)
                .build();
        return pointTransactionRepository.save(transaction);
    }

    public PointTransaction createPointTransaction(PointTransaction transaction) {
        return pointTransactionRepository.save(transaction);
    }

    public PointTransaction getTransactionById(Long id) {
        return pointTransactionRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Point transaction not found with id: " + id));
    }

    public List<PointTransaction> getTransactionsByCustomer(Long customerId) {
        Customer customer = customerService.getCustomerById(customerId);
        return pointTransactionRepository.findByCustomer(customer);
    }

    public List<PointTransaction> getPendingTransactions() {
        return pointTransactionRepository.findByApprovedFalse();
    }

    public List<PointTransaction> getPendingTransactionsByCustomer(Long customerId) {
        Customer customer = customerService.getCustomerById(customerId);
        return pointTransactionRepository.findByCustomerAndApprovedFalse(customer);
    }

    public PointTransaction approveTransaction(Long transactionId) {
        PointTransaction transaction = getTransactionById(transactionId);
        if (transaction.getApproved()) {
            throw new IllegalArgumentException("Transaction already approved");
        }
        transaction.setApproved(true);
        transaction.setApprovedAt(LocalDateTime.now());
        // Add points to customer
        customerService.addPointsToCustomer(transaction.getCustomer().getId(), transaction.getPoints());
        return pointTransactionRepository.save(transaction);
    }

    public void rejectTransaction(Long transactionId, String notes) {
        PointTransaction transaction = getTransactionById(transactionId);
        if (transaction.getApproved()) {
            throw new IllegalArgumentException("Cannot reject already approved transaction");
        }
        transaction.setNotes(notes);
        pointTransactionRepository.delete(transaction);
    }
    public List<PointTransaction> getAllTransactions() {
        return pointTransactionRepository.findAll();
    }
    public void deleteTransaction(Long id) {
        if (!pointTransactionRepository.existsById(id)) {
            throw new EntityNotFoundException("Point transaction not found with id: " + id);
        }
        pointTransactionRepository.deleteById(id);
    }
}
