package repository;

import entity.GatewayCredential;
import org.springframework.data.jpa.repository.JpaRepository;

public interface GatewayCredentialRepository extends JpaRepository<GatewayCredential, Long> {

}