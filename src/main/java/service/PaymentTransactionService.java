package service;

import dto.TransactionDTO;
import entity.PaymentTransaction;
import entity.User;
import org.springframework.stereotype.Service;
import repository.PaymentTransactionRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PaymentTransactionService {

    private final PaymentTransactionRepository paymentTransactionRepository;

    public PaymentTransactionService(PaymentTransactionRepository paymentTransactionRepository) {
        this.paymentTransactionRepository = paymentTransactionRepository;
    }

    public PaymentTransaction createTransaction(PaymentTransaction transaction) {
        return paymentTransactionRepository.save(transaction);
    }

    public List<TransactionDTO> getAllTransactions() {
        return paymentTransactionRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<TransactionDTO> getTransactionById(Long transactionId) {
        return paymentTransactionRepository.findById(transactionId)
                .map(this::convertToDTO);
    }

    public PaymentTransaction updateTransaction(PaymentTransaction transaction) {
        return paymentTransactionRepository.save(transaction);
    }

    public void deleteTransaction(Long transactionId) {
        paymentTransactionRepository.deleteById(transactionId);
    }

    public List<PaymentTransaction> getTransactionsByUser(User user) {
        return paymentTransactionRepository.findByUser(user);
    }

    public PaymentTransaction getTransactionByReference(String transactionReference) {
        return paymentTransactionRepository.findByTransactionReference(transactionReference);
    }

    private TransactionDTO convertToDTO(PaymentTransaction transaction) {

        return new TransactionDTO(
                transaction.getTransactionId(),
                transaction.getTransactionReference(),
                transaction.getTransactionAmount(),
                transaction.getCurrency(),
                transaction.getTransactionStatus(),
                transaction.getCreatedAt()
        );
    }
}