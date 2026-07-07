package dto;

import java.math.BigDecimal;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class RefundRequestDTO {

    private Long transactionId;

    private BigDecimal refundAmount;

    private String refundReason;
}