package controller;

import entity.GatewayCredential;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.GatewayCredentialService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/gateways")
public class GatewayCredentialController {

    private final GatewayCredentialService gatewayCredentialService;

    public GatewayCredentialController(GatewayCredentialService gatewayCredentialService) {
        this.gatewayCredentialService = gatewayCredentialService;
    }

    @PostMapping
    public ResponseEntity<GatewayCredential> addGateway(@RequestBody GatewayCredential gatewayCredential) {

        GatewayCredential savedGateway = gatewayCredentialService.addGateway(gatewayCredential);

        return new ResponseEntity<>(savedGateway, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<GatewayCredential>> getAllGateways() {

        return ResponseEntity.ok(gatewayCredentialService.getAllGateways());
    }

    @GetMapping("/{credentialId}")
    public ResponseEntity<GatewayCredential> getGatewayById(@PathVariable Long credentialId) {

        Optional<GatewayCredential> gateway =
                gatewayCredentialService.getGatewayById(credentialId);

        return gateway.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{credentialId}")
    public ResponseEntity<GatewayCredential> updateGateway(
            @PathVariable Long credentialId,
            @RequestBody GatewayCredential gatewayCredential) {

        gatewayCredential.setCredentialId(credentialId);

        return ResponseEntity.ok(
                gatewayCredentialService.updateGateway(gatewayCredential)
        );
    }

    @DeleteMapping("/{credentialId}")
    public ResponseEntity<Void> deleteGateway(@PathVariable Long credentialId) {

        gatewayCredentialService.deleteGateway(credentialId);

        return ResponseEntity.noContent().build();
    }
}