package entity;

import java.time.LocalDateTime;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "gateway_credentials")
public class GatewayCredential {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long credentialId;

    @NotBlank
    @Size(max = 50)
    @Column(name = "gateway_name", nullable = false, unique = true)
    private String gatewayName;

    @NotBlank
    @Size(max = 255)
    @Column(name = "api_key", nullable = false)
    private String apiKey;

    @NotBlank
    @Size(max = 255)
    @Column(name = "api_secret", nullable = false)
    private String apiSecret;

    @Size(max = 255)
    @Column(name = "merchant_id", unique = true)
    private String merchantId;

    @Column(nullable = false)
    private Boolean active = true;

    @Column(name = "created_at", nullable = false, updatable = false)
    private LocalDateTime createdAt;

    @Column(name = "updated_at")
    private LocalDateTime updatedAt;

    @PrePersist
    protected void onCreate() {
        createdAt = LocalDateTime.now();
        updatedAt = LocalDateTime.now();

        if (active == null) {
            active = true;
        }
    }

    @PreUpdate
    protected void onUpdate() {
        updatedAt = LocalDateTime.now();
    }
}