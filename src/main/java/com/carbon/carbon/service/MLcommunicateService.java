package com.carbon.carbon.service;

import com.carbon.carbon.dto.SuggestedValues;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service

public class MLcommunicateService {

    @Value("${ml.url}")
    private String url;
    private final RestTemplate restTemplate = new RestTemplate();
    public SuggestedValues callUrl(double electricity, double petrolLitres, double wastage) {

        return restTemplate.getForObject(url+"?electricity="+electricity + "&petrol="+petrolLitres + "&wastage="+wastage, SuggestedValues.class);
    }

}