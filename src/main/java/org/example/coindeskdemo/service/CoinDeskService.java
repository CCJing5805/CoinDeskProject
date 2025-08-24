package org.example.coindeskdemo.service;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.coindeskdemo.model.CoinDeskTransformedData;
import org.example.coindeskdemo.model.CurrencyEnum;
import org.example.coindeskdemo.model.TransformedCurrencyInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

@Service
public class CoinDeskService {

    private static final String COINDESK_API_URL = "https://kengp3.github.io/blog/coindesk.json";

    @Autowired
    private RestTemplate restTemplate;

    private final ObjectMapper objectMapper = new ObjectMapper();

    public JsonNode getCoinDeskData() {
        String response = restTemplate.getForObject(COINDESK_API_URL, String.class);
        try {
            return objectMapper.readTree(response);
        } catch (Exception e) {
            throw new RuntimeException("Error parsing CoinDesk API response", e);
        }
    }

    /**
     * 轉換 CoinDesk 原始資料。
     * @return CoinDeskTransformedData。
     */
    public CoinDeskTransformedData transformCoinDeskData() {
        JsonNode originalData = getCoinDeskData();
        String chartName = originalData.get("chartName").asText();
        String updateTimeStr = originalData.get("time").get("updated").asText();

        DateTimeFormatter originalFormatter = DateTimeFormatter.ofPattern("MMM d, yyyy HH:mm:ss 'UTC'").withLocale(Locale.ENGLISH);
        LocalDateTime originalDateTime = LocalDateTime.parse(updateTimeStr, originalFormatter);
        String updateTime = originalDateTime.format(DateTimeFormatter.ofPattern("yyyy/MM/dd HH:mm:ss"));

        JsonNode bpiNode = originalData.get("bpi");
        List<TransformedCurrencyInfo> currencyInfos = new ArrayList<>();

        bpiNode.fields().forEachRemaining(entry -> {
            String code = entry.getKey();
            JsonNode currencyNode = entry.getValue();

            // 從 CurrencyEnum 取得幣別中文名稱
            String codeName = CurrencyEnum.getChineseNameByCode(code);

            // 取得JSON欄位資訊
            String symbol = currencyNode.get("symbol").asText();
            String rate = currencyNode.get("rate").asText();
            String description = currencyNode.get("description").asText();
            float rateFloat = currencyNode.get("rate_float").floatValue();

            currencyInfos.add(new TransformedCurrencyInfo(
                    chartName,
                    code,
                    codeName,
                    symbol,
                    rate,
                    description,
                    rateFloat,
                    updateTime
            ));
        });

        return new CoinDeskTransformedData(currencyInfos);
    }
}