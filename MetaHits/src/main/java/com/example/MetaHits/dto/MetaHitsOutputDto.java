package com.example.MetaHits.dto;

import com.example.MetaHits.entity.Cabin;
import lombok.Data;

import java.time.LocalDate;

@Data
public class MetaHitsOutputDto {
    private String from;
    private String to;
    private LocalDate date1;
    private LocalDate date2;
    private Integer adults;
    private Integer children;
    private Integer infants;
    private String cabin;
    private String partner;
    private String password;
    private String locale;
    final String currency = "USD";
    private String market;
}
