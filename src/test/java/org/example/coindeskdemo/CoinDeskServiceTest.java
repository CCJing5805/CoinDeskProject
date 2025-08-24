package org.example.coindeskdemo;

import org.example.coindeskdemo.model.CoinDeskTransformedData;
import org.example.coindeskdemo.model.CurrencyEnum;
import org.example.coindeskdemo.model.TransformedCurrencyInfo;
import org.example.coindeskdemo.service.CoinDeskService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.web.client.RestTemplate;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;

/**
 * 針對資料轉換相關邏輯作單元測試。
 */
public class CoinDeskServiceTest {

    @InjectMocks
    private CoinDeskService coinDeskService;

    @Mock
    private RestTemplate restTemplate;

    @BeforeEach
    public void setup() {
        MockitoAnnotations.openMocks(this);
    }

    private static final String MOCK_JSON_RESPONSE = "{\"time\":{\"updated\":\"Sep 2, 2024 07:07:20 UTC\"},\"chartName\":\"Bitcoin\",\"bpi\":{\"USD\":{\"code\":\"USD\",\"symbol\":\"&#36;\",\"rate\":\"57,756.298\",\"description\":\"United States Dollar\",\"rate_float\":57756.2984},\"EUR\":{\"code\":\"EUR\",\"symbol\":\"&euro;\",\"rate\":\"52,243.287\",\"description\":\"Euro\",\"rate_float\":52243.2865},\"JPY\":{\"code\":\"JPY\",\"symbol\":\"&yen;\",\"rate\":\"8,243,287.0000\",\"description\":\"Japanese Yen\",\"rate_float\":8243287.0}}}";

    @Test
    void testTransformCoinDeskData_success() throws Exception {
        when(restTemplate.getForObject(anyString(), eq(String.class))).thenReturn(MOCK_JSON_RESPONSE);

        CoinDeskTransformedData transformedData = coinDeskService.transformCoinDeskData();

        assertNotNull(transformedData);
        assertEquals("2024/09/02 07:07:20", transformedData.getBpi().get(0).getUpdateTime());
        assertEquals("Bitcoin", transformedData.getBpi().get(0).getChartName());
        assertEquals(3, transformedData.getBpi().size());

        TransformedCurrencyInfo usdInfo = transformedData.getBpi().stream().filter(c -> "USD".equals(c.getCode())).findFirst().orElse(null);
        assertNotNull(usdInfo);
        assertEquals(CurrencyEnum.getChineseNameByCode("USD"), usdInfo.getCodeName());
        assertEquals("57,756.298", usdInfo.getRate());
    }
}
