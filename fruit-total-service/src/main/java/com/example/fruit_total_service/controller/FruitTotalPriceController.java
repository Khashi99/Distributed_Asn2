package com.example.fruit_total_service.controller;

import com.example.fruit_total_service.dto.FruitPriceResponse;
import com.example.fruit_total_service.dto.FruitTotalPriceResponse;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.math.BigDecimal;

@RestController
@RequestMapping("/fruit-total-price")
public class FruitTotalPriceController {

    private final RestTemplate restTemplate;

    /**
     * e.g. "http://localhost:8000/fruit-month-price"
     */
    @Value("${fruit.month.service.url}")
    private String fruitMonthServiceUrl;

    @Value("${server.port}")
    private String environment;

    public FruitTotalPriceController(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    @GetMapping("/fruit/{fruit}/month/{month}/quantity/{quantity}")
    public ResponseEntity<FruitTotalPriceResponse> totalPrice(
            @PathVariable String fruit,
            @PathVariable String month,
            @PathVariable BigDecimal quantity
    ) {
        try {
            // 1) Build the URL to call FMP service
            String url = String.format("%s/fruit/%s/month/%s", fruitMonthServiceUrl, fruit, month);

            // 2) Make the HTTP call to FMP
            FruitPriceResponse fmp = restTemplate.getForObject(url, FruitPriceResponse.class);

            // 3) Multiply
            BigDecimal total = fmp.getPrice().multiply(quantity);

            // 4) Build the response
            FruitTotalPriceResponse resp = new FruitTotalPriceResponse(
                    fmp.getId(),
                    fmp.getFruit(),
                    fmp.getMonth(),
                    fmp.getPrice(),
                    quantity,
                    total,
                    environment
            );

            return ResponseEntity.ok(resp);

        } catch (Exception e) {
            // 🔥 Print full error to Docker logs
            e.printStackTrace();

            // Return generic error message
            return ResponseEntity.internalServerError()
                    .body(null);  // or construct an error object if you like
        }
    }
}