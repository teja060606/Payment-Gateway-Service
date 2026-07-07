package service;

import entity.RefundRequest;
import org.springframework.stereotype.Service;
import repository.RefundRequestRepository;

import java.util.List;
import java.util.Optional;

@Service
public class RefundRequestService {

    private final RefundRequestRepository refundRequestRepository;

    public RefundRequestService(RefundRequestRepository refundRequestRepository) {
        this.refundRequestRepository = refundRequestRepository;
    }

    public RefundRequest createRefundRequest(RefundRequest refundRequest) {
        return refundRequestRepository.save(refundRequest);
    }

    public List<RefundRequest> getAllRefundRequests() {
        return refundRequestRepository.findAll();
    }

    public Optional<RefundRequest> getRefundRequestById(Long refundRequestId) {
        return refundRequestRepository.findById(refundRequestId);
    }

    public RefundRequest updateRefundRequest(RefundRequest refundRequest) {
        return refundRequestRepository.save(refundRequest);
    }

    public void deleteRefundRequest(Long refundRequestId) {
        refundRequestRepository.deleteById(refundRequestId);
    }
}