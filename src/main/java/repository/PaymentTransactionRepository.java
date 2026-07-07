package repository;

import entity.PaymentTransaction;
import entity.User;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentTransactionRepository extends JpaRepository<PaymentTransaction, Long> {

    List<PaymentTransaction> findByUser(User user);

    PaymentTransaction findByTransactionReference(String transactionReference);
}