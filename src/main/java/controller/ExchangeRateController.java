package controller;

import entity.ExchangeRate;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import service.ExchangeRateService;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/exchange-rates")
public class ExchangeRateController {

    private final ExchangeRateService exchangeRateService;

    public ExchangeRateController(ExchangeRateService exchangeRateService) {
        this.exchangeRateService = exchangeRateService;
    }

    @PostMapping
    public ResponseEntity<ExchangeRate> addExchangeRate(@RequestBody ExchangeRate exchangeRate) {

        ExchangeRate savedRate = exchangeRateService.addExchangeRate(exchangeRate);

        return new ResponseEntity<>(savedRate, HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<List<ExchangeRate>> getAllExchangeRates() {

        return ResponseEntity.ok(exchangeRateService.getAllExchangeRates());
    }

    @GetMapping("/{exchangeRateId}")
    public ResponseEntity<ExchangeRate> getExchangeRateById(@PathVariable Long exchangeRateId) {

        Optional<ExchangeRate> exchangeRate =
                exchangeRateService.getExchangeRateById(exchangeRateId);

        return exchangeRate.map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{exchangeRateId}")
    public ResponseEntity<ExchangeRate> updateExchangeRate(
            @PathVariable Long exchangeRateId,
            @RequestBody ExchangeRate exchangeRate) {

        exchangeRate.setExchangeRateId(exchangeRateId);

        return ResponseEntity.ok(
                exchangeRateService.updateExchangeRate(exchangeRate)
        );
    }

    @DeleteMapping("/{exchangeRateId}")
    public ResponseEntity<Void> deleteExchangeRate(@PathVariable Long exchangeRateId) {

        exchangeRateService.deleteExchangeRate(exchangeRateId);

        return ResponseEntity.noContent().build();
    }
}