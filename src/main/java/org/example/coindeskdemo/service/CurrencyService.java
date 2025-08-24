package org.example.coindeskdemo.service;

import org.example.coindeskdemo.model.CurrencyId;
import org.example.coindeskdemo.model.CurrencyPo;
import org.example.coindeskdemo.repository.CurrencyRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class CurrencyService {

    @Autowired
    private CurrencyRepository currencyRepository;

    public List<CurrencyPo> getAllCurrencies() {
        return currencyRepository.findAll();
    }

    public Optional<CurrencyPo> getCurrency(String chartName, String code) {
        return currencyRepository.findById(new CurrencyId(chartName, code));
    }

    public CurrencyPo createCurrency(CurrencyPo currency) {
        currency.setCreateUser("System");
        currency.setCreateDatetime(LocalDateTime.now());
        currency.setUpdateUser("System");
        currency.setUpdateDatetime(currency.getUpdateDatetime());
        return currencyRepository.save(currency);
    }

    public Optional<CurrencyPo> updateCurrency(String chartName, String code, CurrencyPo updatedCurrency) {
        return currencyRepository.findById(new CurrencyId(chartName, code))
                .map(currency -> {
                    currency.setCodeName(updatedCurrency.getCodeName());
                    currency.setSymbol(updatedCurrency.getSymbol());
                    currency.setRate(updatedCurrency.getRate());
                    currency.setDescription(updatedCurrency.getDescription());
                    currency.setRateFloat(updatedCurrency.getRateFloat());
                    currency.setUpdateUser("System");
                    currency.setUpdateDatetime(LocalDateTime.now());
                    return currencyRepository.save(currency);
                });
    }

    public void deleteCurrency(String chartName, String code) {
        currencyRepository.deleteById(new CurrencyId(chartName, code));
    }
}