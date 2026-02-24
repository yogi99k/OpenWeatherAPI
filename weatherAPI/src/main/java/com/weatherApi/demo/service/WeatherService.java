package com.weatherApi.demo.service;

import com.weatherApi.demo.model.WeatherResponse;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class WeatherService {
    @Value("${openweather.api.key}")
    private String apiKey;
    @Value("${openweather.api.url}")
    private String apiUrl;
    @Value("${openweather.api.city}")
    private String city;

    public Double getTemperate(){
        String url= String.format("%s?q=%s&appid=%s&units=metric", apiUrl, city, apiKey);
        RestTemplate restTemplate = new RestTemplate();
        WeatherResponse response = restTemplate.getForObject(url, WeatherResponse.class);
        return response != null ? response.getMain().getTemp() : null;
    }

    public String getApiKey() {
        return apiKey;
    }

    public String getApiUrl() {
        return apiUrl;
    }

    public String getCity() {
        return city;
    }
    @PostConstruct
    public void debugConfig() {
        System.out.println("==== OPENWEATHER CONFIG DEBUG ====");
        System.out.println("API URL  = [" + apiUrl + "]");
        System.out.println("API KEY  = [" + apiKey + "]");
        System.out.println("CITY     = [" + city + "]");
    }
}
