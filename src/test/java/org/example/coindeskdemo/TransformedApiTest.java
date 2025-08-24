package org.example.coindeskdemo;

import org.example.coindeskdemo.model.CurrencyId;
import org.example.coindeskdemo.model.CurrencyPo;
import org.example.coindeskdemo.repository.CurrencyRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.hasSize;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 測試呼叫資料轉換的 API,並顯示其內容。
 */
@SpringBootTest
@AutoConfigureMockMvc
public class TransformedApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private CurrencyRepository currencyRepository;

    @BeforeEach
    void setUp() {
        currencyRepository.deleteAll();

        CurrencyPo usd = new CurrencyPo();
        usd.setId(new CurrencyId("Bitcoin", "USD"));
        usd.setDescription("美元");
        currencyRepository.save(usd);

        CurrencyPo gbp = new CurrencyPo();
        gbp.setId(new CurrencyId("Bitcoin", "GBP"));
        gbp.setDescription("英鎊");
        currencyRepository.save(gbp);

        CurrencyPo eur = new CurrencyPo();
        eur.setId(new CurrencyId("Bitcoin", "EUR"));
        eur.setDescription("歐元");
        currencyRepository.save(eur);
    }

    @Test
    void testGetTransformedData() throws Exception {
        mockMvc.perform(get("/api/coindesk/transformed"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$.bpi", hasSize(3)))
                .andExpect(jsonPath("$.bpi[0].code").value("USD"))
                .andExpect(jsonPath("$.bpi[0].codeName").value("美元"))
                .andExpect(jsonPath("$.bpi[1].code").value("GBP"))
                .andExpect(jsonPath("$.bpi[1].codeName").value("英鎊"))
                .andExpect(jsonPath("$.bpi[2].code").value("EUR"))
                .andExpect(jsonPath("$.bpi[2].codeName").value("歐元"));
    }
}