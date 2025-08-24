package org.example.coindeskdemo.model;

public class TransformedCurrencyInfo {
    private String chartName;
    private String code;
    private String codeName;
    private String symbol;
    private String rate;
    private String description;
    private float rateFloat;
    private String updateTime;

    public TransformedCurrencyInfo(String chartName, String code, String codeName, String symbol, String rate, String description, float rateFloat, String updateTime) {
        this.chartName = chartName;
        this.code = code;
        this.codeName = codeName;
        this.symbol = symbol;
        this.rate = rate;
        this.description = description;
        this.rateFloat = rateFloat;
        this.updateTime = updateTime;
    }

    public String getChartName() {
        return chartName;
    }

    public String getCode() {
        return code;
    }

    public String getCodeName() {
        return codeName;
    }

    public String getSymbol() {
        return symbol;
    }

    public String getRate() {
        return rate;
    }

    public String getDescription() {
        return description;
    }

    public float getRateFloat() {
        return rateFloat;
    }

    public String getUpdateTime() {
        return updateTime;
    }
}