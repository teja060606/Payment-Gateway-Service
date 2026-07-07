package controller;

import entity.PaymentDispute;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.PaymentDisputeService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/disputes")
public class PaymentDisputeController {

    private final PaymentDisputeService paymentDisputeService;

    public PaymentDisputeController(PaymentDisputeService paymentDisputeService) {
        this.paymentDisputeService = paymentDisputeService;
    }

    @PostMapping
    public ResponseEntity<PaymentDispute> createDispute(@RequestBody PaymentDispute paymentDispute) {

        PaymentDispute savedDispute = paymentDisputeService.createDispute(paymentDispute);

        return new ResponseEntity<>(savedDispute, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<PaymentDispute>> getAllDisputes() {

        return ResponseEntity.ok(paymentDisputeService.getAllDisputes());
    }

    @GetMapping("/{disputeId}")
    public ResponseEntity<PaymentDispute> getDisputeById(@PathVariable Long disputeId) {

        Optional<PaymentDispute> paymentDispute =
                paymentDisputeService.getDisputeById(disputeId);

        return paymentDispute.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{disputeId}")
    public ResponseEntity<PaymentDispute> updateDispute(
            @PathVariable Long disputeId,
            @RequestBody PaymentDispute paymentDispute) {

        paymentDispute.setDisputeId(disputeId);

        return ResponseEntity.ok(
                paymentDisputeService.updateDispute(paymentDispute)
        );
    }

    @DeleteMapping("/{disputeId}")
    public ResponseEntity<Void> deleteDispute(@PathVariable Long disputeId) {

        paymentDisputeService.deleteDispute(disputeId);

        return ResponseEntity.noContent().build();
    }
}