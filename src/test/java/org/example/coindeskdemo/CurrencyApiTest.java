package org.example.coindeskdemo;

import com.fasterxml.jackson.databind.ObjectMapper;
import org.example.coindeskdemo.model.CurrencyId;
import org.example.coindeskdemo.model.CurrencyPo;
import org.example.coindeskdemo.repository.CurrencyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.delete;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.put;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 測試呼叫幣別對應表資料 CRUD API,並顯示其內容。
 */
@SpringBootTest
public class CurrencyApiTest {

    @Autowired
    private WebApplicationContext webApplicationContext;

    @Autowired
    private CurrencyRepository currencyRepository;

    private MockMvc mockMvc;
    private final ObjectMapper objectMapper = new ObjectMapper();

    @BeforeEach
    void setUp() {
        mockMvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
        currencyRepository.deleteAll(); // 確保測試前資料庫是空的
    }

    @Test
    void testCreateAndGetCurrency() throws Exception {
        // 1.建立資料
        CurrencyPo newCurrency = new CurrencyPo();
        newCurrency.setId(new CurrencyId("Bitcoin", "TWD"));
        newCurrency.setDescription("新台幣");
        newCurrency.setSymbol("NT$");
        newCurrency.setRateFloat(new BigDecimal("123456.78"));
        newCurrency.setCodeName("新台幣");

        mockMvc.perform(post("/api/currencies")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(newCurrency)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id.code").value("TWD"))
                .andExpect(jsonPath("$.codeName").value("新台幣"));

        // 2.驗證
        assertTrue(currencyRepository.findById(new CurrencyId("Bitcoin", "TWD")).isPresent());

        // 3.測試GET
        mockMvc.perform(get("/api/currencies/Bitcoin/TWD"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id.code").value("TWD"))
                .andExpect(jsonPath("$.codeName").value("新台幣"));
    }

    @Test
    void testUpdateCurrency() throws Exception {
        // 1.建立一筆資料
        CurrencyPo existing = new CurrencyPo();
        existing.setId(new CurrencyId("Bitcoin", "USD"));
        existing.setDescription("Description");
        existing.setCodeName("CodeName");
        currencyRepository.save(existing);

        // 2.更新
        CurrencyPo updated = new CurrencyPo();
        updated.setId(new CurrencyId("Bitcoin", "USD"));
        updated.setDescription("美元");
        updated.setCodeName("美元");

        mockMvc.perform(put("/api/currencies/Bitcoin/USD")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content(objectMapper.writeValueAsString(updated)))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.description").value("美元"))
                .andExpect(jsonPath("$.codeName").value("美元"));

        // 3.驗證
        CurrencyPo found = currencyRepository.findById(new CurrencyId("Bitcoin", "USD")).get();
        assertEquals("美元", found.getDescription());
        assertEquals("美元", found.getCodeName());
    }

    @Test
    void testDeleteCurrency() throws Exception {
        // 1.建立一筆資料
        CurrencyPo existing = new CurrencyPo();
        existing.setId(new CurrencyId("Bitcoin", "GBP"));
        existing.setDescription("英鎊");
        currencyRepository.save(existing);

        // 2.測試DELETE
        mockMvc.perform(delete("/api/currencies/Bitcoin/GBP"))
                .andDo(print())
                .andExpect(status().isNoContent());

        // 3.驗證
        assertFalse(currencyRepository.findById(new CurrencyId("Bitcoin", "GBP")).isPresent());
    }

    @Test
    void testGetAllCurrencies() throws Exception {
        CurrencyPo usd = new CurrencyPo();
        usd.setId(new CurrencyId("Bitcoin", "USD"));
        currencyRepository.save(usd);

        CurrencyPo eur = new CurrencyPo();
        eur.setId(new CurrencyId("Bitcoin", "EUR"));
        currencyRepository.save(eur);

        mockMvc.perform(get("/api/currencies"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.length()").value(2));
    }
}