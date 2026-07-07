package controller;

import dto.TransactionDTO;
import entity.PaymentTransaction;
import entity.User;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.PaymentTransactionService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transactions")
public class PaymentTransactionController {

    private final PaymentTransactionService paymentTransactionService;

    public PaymentTransactionController(PaymentTransactionService paymentTransactionService) {
        this.paymentTransactionService = paymentTransactionService;
    }

    @PostMapping
    public ResponseEntity<PaymentTransaction> createTransaction(@RequestBody PaymentTransaction transaction) {

        PaymentTransaction savedTransaction = paymentTransactionService.createTransaction(transaction);

        return new ResponseEntity<>(savedTransaction, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TransactionDTO>> getAllTransactions() {

        return ResponseEntity.ok(paymentTransactionService.getAllTransactions());
    }

    @GetMapping("/{transactionId}")
    public ResponseEntity<TransactionDTO> getTransactionById(@PathVariable Long transactionId) {

        Optional<TransactionDTO> transaction =
                paymentTransactionService.getTransactionById(transactionId);

        return transaction.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @GetMapping("/reference/{reference}")
    public ResponseEntity<PaymentTransaction> getTransactionByReference(
            @PathVariable String reference) {

        PaymentTransaction transaction =
                paymentTransactionService.getTransactionByReference(reference);

        if (transaction == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(transaction);
    }

    @GetMapping("/user")
    public ResponseEntity<List<PaymentTransaction>> getTransactionsByUser(
            @RequestBody User user) {

        return ResponseEntity.ok(
                paymentTransactionService.getTransactionsByUser(user)
        );
    }

    @PutMapping("/{transactionId}")
    public ResponseEntity<PaymentTransaction> updateTransaction(
            @PathVariable Long transactionId,
            @RequestBody PaymentTransaction transaction) {

        transaction.setTransactionId(transactionId);

        return ResponseEntity.ok(
                paymentTransactionService.updateTransaction(transaction)
        );
    }

    @DeleteMapping("/{transactionId}")
    public ResponseEntity<Void> deleteTransaction(@PathVariable Long transactionId) {

        paymentTransactionService.deleteTransaction(transactionId);

        return ResponseEntity.noContent().build();
    }
}