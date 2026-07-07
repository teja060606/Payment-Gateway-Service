package dto;

import java.math.BigDecimal;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PaymentResponseDTO {

    private String transactionReference;

    private BigDecimal amount;

    private String currency;

    private String transactionStatus;

    private String paymentGateway;
}