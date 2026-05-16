package com.migs.loyalty.repository;
import com.migs.loyalty.model.PointTransaction;
import com.migs.loyalty.model.Customer;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
@Repository
public interface PointTransactionRepository extends JpaRepository<PointTransaction, Long> {
    List<PointTransaction> findByCustomer(Customer customer);
    List<PointTransaction> findByApprovedFalse();
    List<PointTransaction> findByCustomerAndApprovedFalse(Customer customer);
}
