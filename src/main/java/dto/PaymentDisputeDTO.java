package dto;

import java.math.BigDecimal;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PaymentDisputeDTO {

    private Long transactionId;

    private BigDecimal disputedAmount;

    private String disputeReason;
}