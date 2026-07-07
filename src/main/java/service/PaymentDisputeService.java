package service;

import entity.PaymentDispute;
import org.springframework.stereotype.Service;
import repository.PaymentDisputeRepository;

import java.util.List;
import java.util.Optional;

@Service
public class PaymentDisputeService {

    private final PaymentDisputeRepository paymentDisputeRepository;

    public PaymentDisputeService(PaymentDisputeRepository paymentDisputeRepository) {
        this.paymentDisputeRepository = paymentDisputeRepository;
    }

    public PaymentDispute createDispute(PaymentDispute paymentDispute) {
        return paymentDisputeRepository.save(paymentDispute);
    }

    public List<PaymentDispute> getAllDisputes() {
        return paymentDisputeRepository.findAll();
    }

    public Optional<PaymentDispute> getDisputeById(Long disputeId) {
        return paymentDisputeRepository.findById(disputeId);
    }

    public PaymentDispute updateDispute(PaymentDispute paymentDispute) {
        return paymentDisputeRepository.save(paymentDispute);
    }

    public void deleteDispute(Long disputeId) {
        paymentDisputeRepository.deleteById(disputeId);
    }
}