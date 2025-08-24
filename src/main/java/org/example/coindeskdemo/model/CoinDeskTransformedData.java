package org.example.coindeskdemo.model;

import lombok.Getter;

import java.util.List;

@Getter
public class CoinDeskTransformedData {
    private List<TransformedCurrencyInfo> bpi;

    public CoinDeskTransformedData(List<TransformedCurrencyInfo> bpi) {
        this.bpi = bpi;
    }

}