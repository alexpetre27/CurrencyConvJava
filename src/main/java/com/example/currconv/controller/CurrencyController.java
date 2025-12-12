package com.example.currconv.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.currconv.model.ConversionHistory;
import com.example.currconv.service.CurrencyService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;


@RestController
@RequestMapping("/api/currency")
public class CurrencyController {
    private final CurrencyService currencyService;

    @GetMapping("/history")
    public List<ConversionHistory> getHistory() {
        return currencyService.getConversionHistory();
    }
    

    public CurrencyController(CurrencyService currencyService) {
        this.currencyService = currencyService;
    }
    @GetMapping("/convert")
    public String convertCurrency(@RequestParam String from, @RequestParam String to, @RequestParam double amount){
        double result = currencyService.convert(from, to, amount);
        return String.format("%.2f %s = %.2f %s", amount, from, result,to);
    }
}
