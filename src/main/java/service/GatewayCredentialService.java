package service;

import entity.GatewayCredential;
import org.springframework.stereotype.Service;
import repository.GatewayCredentialRepository;

import java.util.List;
import java.util.Optional;

@Service
public class GatewayCredentialService {

    private final GatewayCredentialRepository gatewayCredentialRepository;

    public GatewayCredentialService(GatewayCredentialRepository gatewayCredentialRepository) {
        this.gatewayCredentialRepository = gatewayCredentialRepository;
    }

    public GatewayCredential addGateway(GatewayCredential gatewayCredential) {
        return gatewayCredentialRepository.save(gatewayCredential);
    }

    public List<GatewayCredential> getAllGateways() {
        return gatewayCredentialRepository.findAll();
    }

    public Optional<GatewayCredential> getGatewayById(Long credentialId) {
        return gatewayCredentialRepository.findById(credentialId);
    }

    public GatewayCredential updateGateway(GatewayCredential gatewayCredential) {
        return gatewayCredentialRepository.save(gatewayCredential);
    }

    public void deleteGateway(Long credentialId) {
        gatewayCredentialRepository.deleteById(credentialId);
    }
}