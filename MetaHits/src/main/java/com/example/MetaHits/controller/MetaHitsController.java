package com.example.MetaHits.controller;

import com.example.MetaHits.entity.Cabin;
import com.example.MetaHits.service.MetaHitsService;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.MeterRegistry;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDate;

@RestController
public class MetaHitsController {
    @Autowired
    private MetaHitsService metaHitsService;
//    @Autowired
//    MeterRegistry registry;

    private final Counter addDataCounter;

    public MetaHitsController(MeterRegistry registry) {
        this.addDataCounter = Counter.builder("custom_adddata_counter")
                .description("Counts how many times /adddata was called")
                .register(registry);
    }

    @PostMapping("/adddata")
    public ResponseEntity<?> receiveHits(@RequestParam String from, @RequestParam String to,
                                         @RequestParam LocalDate date1,@RequestParam LocalDate date2,
                                         @RequestParam(defaultValue = "1") Integer adults,@RequestParam(defaultValue = "0") Integer children,
                                         @RequestParam(defaultValue = "0") Integer infants,@RequestParam String cabin,
                                         @RequestParam String partner,@RequestParam String password,
                                         @RequestParam(defaultValue = "en") String locale,@RequestParam(defaultValue = "USD") String currency,
                                         @RequestParam(defaultValue = "us") String market){
        addDataCounter.increment();
        return ResponseEntity.ok(metaHitsService.receiveClick(from, to,
                date1, date2,
                adults, children,
                infants, cabin,
                partner, password,
                locale, currency,
                market));
    }
    @GetMapping("/firstapi")
    public ResponseEntity<String> firstController(){
        return ResponseEntity.ok("First Controller!!");
    }
    @GetMapping("/secondapi")
    public ResponseEntity<String> secondController(){
        return ResponseEntity.ok("Second Controller!!");
    }
}
