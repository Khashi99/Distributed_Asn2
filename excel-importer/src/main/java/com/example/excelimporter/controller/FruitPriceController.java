package com.example.excelimporter.controller;

import com.example.excelimporter.dto.FruitPriceResponse;
import com.example.excelimporter.model.FruitPrice;
import com.example.excelimporter.repository.FruitPriceRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.time.Month;
import java.util.Arrays;

@RestController
@RequestMapping("/fruit-month-price")
public class FruitPriceController {

    private final FruitPriceRepository repository;

    @Value("${server.port}")
    private String environment;

    public FruitPriceController(FruitPriceRepository repository) {
        this.repository = repository;
    }

    @GetMapping("/fruit/{fruit}/month/{monthAbbrev}")
    public ResponseEntity<FruitPriceResponse> getFruitPrice(
            @PathVariable String fruit,
            @PathVariable String monthAbbrev) {

        Month month = parseMonthAbbrev(monthAbbrev);

        FruitPrice price = repository
                .findByFruitIgnoreCaseAndMonth(fruit, month)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "No price found for fruit=" + fruit + " in month=" + month));

        FruitPriceResponse resp = new FruitPriceResponse(
                price.getId(),
                price.getFruit(),
                price.getMonth().name(),
                price.getPrice(),
                environment
        );

        return ResponseEntity.ok(resp);
    }

    /**
     * Try to parse a full MONTH name first (e.g. "JANUARY"), otherwise
     * match against the 3‑letter abbreviation (e.g. "jan", "JAN", "Jan").
     */
    private Month parseMonthAbbrev(String monthAbbrev) {
        String up = monthAbbrev.toUpperCase();
        // 1) Full name?
        try {
            return Month.valueOf(up);
        } catch (IllegalArgumentException fullFail) {
            // 2) Match 3‑letter abbr.
            return Arrays.stream(Month.values())
                    .filter(m -> m.name().substring(0, 3).equalsIgnoreCase(monthAbbrev))
                    .findFirst()
                    .orElseThrow(() -> new ResponseStatusException(
                            HttpStatus.BAD_REQUEST,
                            "Invalid month: " + monthAbbrev
                    ));
        }
    }
}