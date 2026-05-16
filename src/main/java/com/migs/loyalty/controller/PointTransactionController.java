package com.migs.loyalty.controller;
import com.migs.loyalty.model.PointTransaction;
import com.migs.loyalty.service.PointTransactionService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
@RestController
@RequestMapping("/api/transactions")
@RequiredArgsConstructor
@CrossOrigin(origins = "*")
public class PointTransactionController {

    private final PointTransactionService pointTransactionService;

    @PostMapping
    public ResponseEntity<PointTransaction> createPointTransaction(@Valid @RequestBody PointTransaction transaction) {
        PointTransaction newTransaction = pointTransactionService.createPointTransaction(transaction);
        return ResponseEntity.status(HttpStatus.CREATED).body(newTransaction);
    }

    @PostMapping("/customer/{customerId}")
    public ResponseEntity<PointTransaction> createPointTransactionForCustomer(
            @PathVariable Long customerId,
            @RequestParam Long points) {
        PointTransaction transaction = pointTransactionService.createPointTransaction(customerId, points);
        return ResponseEntity.status(HttpStatus.CREATED).body(transaction);
    }

    @GetMapping("/{id}")
    public ResponseEntity<PointTransaction> getTransaction(@PathVariable Long id) {
        PointTransaction transaction = pointTransactionService.getTransactionById(id);
        return ResponseEntity.ok(transaction);
    }

    @GetMapping("/customer/{customerId}")
    public ResponseEntity<List<PointTransaction>> getTransactionsByCustomer(@PathVariable Long customerId) {
        List<PointTransaction> transactions = pointTransactionService.getTransactionsByCustomer(customerId);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/pending")
    public ResponseEntity<List<PointTransaction>> getPendingTransactions() {
        List<PointTransaction> transactions = pointTransactionService.getPendingTransactions();
        return ResponseEntity.ok(transactions);
    }

    @GetMapping("/pending/customer/{customerId}")
    public ResponseEntity<List<PointTransaction>> getPendingTransactionsByCustomer(@PathVariable Long customerId) {
        List<PointTransaction> transactions = pointTransactionService.getPendingTransactionsByCustomer(customerId);
        return ResponseEntity.ok(transactions);
    }

    @GetMapping
    public ResponseEntity<List<PointTransaction>> getAllTransactions() {
        List<PointTransaction> transactions = pointTransactionService.getAllTransactions();
        return ResponseEntity.ok(transactions);
    }

    @PutMapping("/{id}/approve")
    public ResponseEntity<PointTransaction> approveTransaction(@PathVariable Long id) {
        PointTransaction transaction = pointTransactionService.approveTransaction(id);
        return ResponseEntity.ok(transaction);
    }

    @DeleteMapping("/{id}/reject")
    public ResponseEntity<Void> rejectTransaction(@PathVariable Long id, @RequestParam(required = false) String notes) {
        pointTransactionService.rejectTransaction(id, notes);
        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long id) {
        pointTransactionService.deleteTransaction(id);
        return ResponseEntity.noContent().build();
    }
}
