package service;

import entity.TransactionLog;
import org.springframework.stereotype.Service;
import repository.TransactionLogRepository;

import java.util.List;
import java.util.Optional;

@Service
public class TransactionLogService {

    private final TransactionLogRepository transactionLogRepository;

    public TransactionLogService(TransactionLogRepository transactionLogRepository) {
        this.transactionLogRepository = transactionLogRepository;
    }

    public TransactionLog createTransactionLog(TransactionLog transactionLog) {
        return transactionLogRepository.save(transactionLog);
    }

    public List<TransactionLog> getAllTransactionLogs() {
        return transactionLogRepository.findAll();
    }

    public Optional<TransactionLog> getTransactionLogById(Long logId) {
        return transactionLogRepository.findById(logId);
    }

    public TransactionLog updateTransactionLog(TransactionLog transactionLog) {
        return transactionLogRepository.save(transactionLog);
    }

    public void deleteTransactionLog(Long logId) {
        transactionLogRepository.deleteById(logId);
    }
}