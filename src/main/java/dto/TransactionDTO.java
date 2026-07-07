package dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class TransactionDTO {

    private Long transactionId;

    private String transactionReference;

    private BigDecimal transactionAmount;

    private String currency;

    private String transactionStatus;

    private LocalDateTime createdAt;
}