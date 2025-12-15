package com.example.MetaHits.service;

import com.example.MetaHits.dto.MetaHitsOutputDto;
import com.example.MetaHits.entity.Cabin;
import com.example.MetaHits.entity.MetaHits;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@Service
public class MetaHitsService {

    public MetaHitsOutputDto receiveClick(String from, String to,
                               LocalDate date1, LocalDate date2,
                               Integer adult, Integer children,
                               Integer infants, String cabin,
                               String partner, String password,
                               String locale,String currency,
                               String market){
        MetaHitsOutputDto outputDto = new MetaHitsOutputDto();
        outputDto.setFrom(from);
        outputDto.setTo(to);
        outputDto.setDate1(date1);
        outputDto.setDate2(date2);
        outputDto.setAdults(adult);
        outputDto.setChildren(children);
        outputDto.setInfants(infants);
        outputDto.setMarket(market);
        outputDto.setLocale(locale);
        outputDto.setPartner(partner);
        outputDto.setPassword(password);
        outputDto.setCabin(new Cabin().getCabin(cabin));
        return outputDto ;
    }
}
