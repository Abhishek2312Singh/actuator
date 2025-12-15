package com.example.MetaHits.entity;

import java.util.HashMap;
import java.util.Map;

public class Cabin {
    Map<String,String> cabin = Map.of(
            "Y","economy",
            "C" , "business",
            "F" , "first/premium"
    );
    public String getCabin(String key){
        return cabin.get(key);
    }
}
