package org.example.coindeskdemo.model;

import javax.persistence.Embeddable;
import java.io.Serializable;
import java.util.Objects;

@Embeddable
public class CurrencyId implements Serializable {

    private String chartName;
    private String code;

    public CurrencyId() {
    }

    public CurrencyId(String chartName, String code) {
        this.chartName = chartName;
        this.code = code;
    }

    public String getChartName() {
        return chartName;
    }

    public void setChartName(String chartName) {
        this.chartName = chartName;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CurrencyId that = (CurrencyId) o;
        return Objects.equals(chartName, that.chartName) && Objects.equals(code, that.code);
    }

    @Override
    public int hashCode() {
        return Objects.hash(chartName, code);
    }
}
