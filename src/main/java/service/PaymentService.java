package service;

import com.ravi.paymentgateway.exception.ResourceNotFoundException;
import dto.PaymentRequestDTO;
import dto.PaymentResponseDTO;
import entity.GatewayCredential;
import entity.Payment;
import entity.User;
import org.springframework.stereotype.Service;
import repository.GatewayCredentialRepository;
import repository.PaymentRepository;
import repository.UserRepository;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
public class PaymentService {

    private final PaymentRepository paymentRepository;
    private final UserRepository userRepository;
    private final GatewayCredentialRepository gatewayCredentialRepository;

    public PaymentService(PaymentRepository paymentRepository,
                          UserRepository userRepository,
                          GatewayCredentialRepository gatewayCredentialRepository) {
        this.paymentRepository = paymentRepository;
        this.userRepository = userRepository;
        this.gatewayCredentialRepository = gatewayCredentialRepository;
    }

    public PaymentResponseDTO createPayment(PaymentRequestDTO request) {

        User user = userRepository.findById(request.getUserId())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        GatewayCredential gateway = gatewayCredentialRepository.findById(request.getGatewayId())
                .orElseThrow(() -> new ResourceNotFoundException("Gateway not found"));

        Payment payment = new Payment();

        payment.setUser(user);
        payment.setGatewayCredential(gateway);
        payment.setAmount(request.getAmount());
        payment.setCurrency(request.getCurrency());

        Payment savedPayment = paymentRepository.save(payment);

        return convertToDTO(savedPayment);
    }

    public List<PaymentResponseDTO> getAllPayments() {
        return paymentRepository.findAll()
                .stream()
                .map(this::convertToDTO)
                .collect(Collectors.toList());
    }

    public Optional<PaymentResponseDTO> getPaymentById(Long paymentId) {
        return paymentRepository.findById(paymentId)
                .map(this::convertToDTO);
    }

    public void deletePayment(Long paymentId) {
        paymentRepository.deleteById(paymentId);
    }

    private PaymentResponseDTO convertToDTO(Payment payment) {
        return new PaymentResponseDTO(
                payment.getPaymentReference(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getPaymentStatus(),
                payment.getGatewayCredential().getGatewayName()
        );
    }
}