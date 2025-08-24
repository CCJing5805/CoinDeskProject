package org.example.coindeskdemo.controller;

import com.fasterxml.jackson.databind.JsonNode;
import org.example.coindeskdemo.model.CoinDeskTransformedData;
import org.example.coindeskdemo.model.CurrencyPo;
import org.example.coindeskdemo.service.CoinDeskService;
import org.example.coindeskdemo.service.CurrencyService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api")
public class CoinDeskDemoController {

    @Autowired
    private CoinDeskService coinDeskService;

    @Autowired
    private CurrencyService currencyService;

    //取得CoinDesk的資料
    @GetMapping("/coindesk")
    public ResponseEntity<JsonNode> getCoinDeskData() {
        JsonNode data = coinDeskService.getCoinDeskData();
        return ResponseEntity.ok(data);
    }

    //將CoinDesk的資料轉換
    @GetMapping("/coindesk/transformed")
    public ResponseEntity<CoinDeskTransformedData> getTransformedCoinDeskData() {
        CoinDeskTransformedData data = coinDeskService.transformCoinDeskData();
        return ResponseEntity.ok(data);
    }

    //取得所有幣別資訊
    @GetMapping("/currencies")
    public List<CurrencyPo> getAllCurrencies() {
        return currencyService.getAllCurrencies();
    }

    //取得幣別資訊 by chartName & code
    @GetMapping("/currencies/{chartName}/{code}")
    public ResponseEntity<CurrencyPo> getCurrencyById(@PathVariable String chartName, @PathVariable String code) {
        return currencyService.getCurrency(chartName, code)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    //新增幣別
    @PostMapping("/currencies")
    public CurrencyPo createCurrency(@RequestBody CurrencyPo currency) {
        return currencyService.createCurrency(currency);
    }

    //更新幣別資訊 by chartName & code
    @PutMapping("/currencies/{chartName}/{code}")
    public ResponseEntity<CurrencyPo> updateCurrency(@PathVariable String chartName, @PathVariable String code, @RequestBody CurrencyPo currency) {
        return currencyService.updateCurrency(chartName, code, currency)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    //刪除幣別資訊 by chartName & code
    @DeleteMapping("/currencies/{chartName}/{code}")
    public ResponseEntity<Void> deleteCurrency(@PathVariable String chartName, @PathVariable String code) {
        currencyService.deleteCurrency(chartName, code);
        return ResponseEntity.noContent().build();
    }
}
