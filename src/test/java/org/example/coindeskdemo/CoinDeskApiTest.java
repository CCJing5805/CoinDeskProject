package org.example.coindeskdemo;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;

import static org.hamcrest.Matchers.containsString;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultHandlers.print;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

/**
 * 測試呼叫 coindesk API,並顯示其內容。
 */
@SpringBootTest
@AutoConfigureMockMvc
public class CoinDeskApiTest {

    @Autowired
    private MockMvc mockMvc;

    @Test
    void testGetCoinDeskData() throws Exception {
        mockMvc.perform(get("/api/coindesk"))
                .andDo(print())
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(content().string(containsString("time")))
                .andExpect(content().string(containsString("chartName")))
                .andExpect(content().string(containsString("bpi")));
    }
}