package service;

import entity.ExchangeRate;
import org.springframework.stereotype.Service;
import repository.ExchangeRateRepository;

import java.util.List;
import java.util.Optional;

@Service
public class ExchangeRateService {

    private final ExchangeRateRepository exchangeRateRepository;

    public ExchangeRateService(ExchangeRateRepository exchangeRateRepository) {
        this.exchangeRateRepository = exchangeRateRepository;
    }

    public ExchangeRate addExchangeRate(ExchangeRate exchangeRate) {
        return exchangeRateRepository.save(exchangeRate);
    }

    public List<ExchangeRate> getAllExchangeRates() {
        return exchangeRateRepository.findAll();
    }

    public Optional<ExchangeRate> getExchangeRateById(Long exchangeRateId) {
        return exchangeRateRepository.findById(exchangeRateId);
    }

    public ExchangeRate updateExchangeRate(ExchangeRate exchangeRate) {
        return exchangeRateRepository.save(exchangeRate);
    }

    public void deleteExchangeRate(Long exchangeRateId) {
        exchangeRateRepository.deleteById(exchangeRateId);
    }
}