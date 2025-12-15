package com.example.MetaHits.entity;

import lombok.Data;

import java.time.LocalDate;
import java.util.Map;

@Data
public class MetaHits {
    private String from;
    private String to;
    private LocalDate date1;
    private LocalDate date2;
    private Integer adults;
    private Integer children;
    private Integer infants;
    private Cabin cabin;
    private String partner;
    private String password;
    private String locale;
    final String currency = "USD";
    private String market;
}
