package controller;

import entity.RefundRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.RefundRequestService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/refunds")
public class RefundRequestController {

    private final RefundRequestService refundRequestService;

    public RefundRequestController(RefundRequestService refundRequestService) {
        this.refundRequestService = refundRequestService;
    }

    @PostMapping("/request")
    public ResponseEntity<RefundRequest> createRefundRequest(@RequestBody RefundRequest refundRequest) {

        RefundRequest savedRefund = refundRequestService.createRefundRequest(refundRequest);

        return new ResponseEntity<>(savedRefund, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<RefundRequest>> getAllRefundRequests() {

        return ResponseEntity.ok(refundRequestService.getAllRefundRequests());
    }

    @GetMapping("/{refundRequestId}")
    public ResponseEntity<RefundRequest> getRefundRequestById(@PathVariable Long refundRequestId) {

        Optional<RefundRequest> refundRequest =
                refundRequestService.getRefundRequestById(refundRequestId);

        return refundRequest.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{refundRequestId}")
    public ResponseEntity<RefundRequest> updateRefundRequest(
            @PathVariable Long refundRequestId,
            @RequestBody RefundRequest refundRequest) {

        refundRequest.setRefundRequestId(refundRequestId);

        return ResponseEntity.ok(
                refundRequestService.updateRefundRequest(refundRequest)
        );
    }

    @DeleteMapping("/{refundRequestId}")
    public ResponseEntity<Void> deleteRefundRequest(@PathVariable Long refundRequestId) {

        refundRequestService.deleteRefundRequest(refundRequestId);

        return ResponseEntity.noContent().build();
    }
}