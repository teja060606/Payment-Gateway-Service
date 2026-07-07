package controller;

import entity.TransactionLog;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.TransactionLogService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/transaction-logs")
public class TransactionLogController {

    private final TransactionLogService transactionLogService;

    public TransactionLogController(TransactionLogService transactionLogService) {
        this.transactionLogService = transactionLogService;
    }

    @PostMapping
    public ResponseEntity<TransactionLog> createTransactionLog(@RequestBody TransactionLog transactionLog) {

        TransactionLog savedLog = transactionLogService.createTransactionLog(transactionLog);

        return new ResponseEntity<>(savedLog, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<TransactionLog>> getAllTransactionLogs() {

        return ResponseEntity.ok(transactionLogService.getAllTransactionLogs());
    }

    @GetMapping("/{logId}")
    public ResponseEntity<TransactionLog> getTransactionLogById(@PathVariable Long logId) {

        Optional<TransactionLog> transactionLog =
                transactionLogService.getTransactionLogById(logId);

        return transactionLog.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{logId}")
    public ResponseEntity<TransactionLog> updateTransactionLog(
            @PathVariable Long logId,
            @RequestBody TransactionLog transactionLog) {

        transactionLog.setLogId(logId);

        return ResponseEntity.ok(
                transactionLogService.updateTransactionLog(transactionLog)
        );
    }

    @DeleteMapping("/{logId}")
    public ResponseEntity<Void> deleteTransactionLog(@PathVariable Long logId) {

        transactionLogService.deleteTransactionLog(logId);

        return ResponseEntity.noContent().build();
    }
}