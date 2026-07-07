package dto;

import java.math.BigDecimal;

import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@ToString
public class PaymentRequestDTO {

    private Long userId;

    private Long gatewayId;

    private BigDecimal amount;

    private String currency;
}