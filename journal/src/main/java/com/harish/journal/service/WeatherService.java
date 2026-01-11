package com.harish.journal.service;

import com.harish.journal.api.response.WeatherResponse;
import com.harish.journal.cache.AppCache;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.security.Key;

@Service
public class WeatherService {

    @Value("${weather.api.key}")
    private String apiKey;




    @Autowired
    private RestTemplate restTemplate;

    @Autowired
    private AppCache appCache;

   public WeatherResponse getWeather(String city) {
        String finalUrl = appCache.appCache.get(AppCache.keys.WEATHER_API.toString()).replace("<city>",city).replace("<apikey>", apiKey);
        ResponseEntity<WeatherResponse> response =
                restTemplate.exchange(
                        finalUrl,
                        HttpMethod.GET,
                        null,
                        WeatherResponse.class
                );

        return response.getBody();
    }
}


/**
 * for post
 public class User {
 private String username;
 private String password;
 }
 HttpHeaders headers = new HttpHeaders();
 headers.setContentType(MediaType.APPLICATION_JSON);
 headers.set("Authorization", "Bearer token123");

 User = new User("ram", "1234");

 HttpEntity<User> entity = new HttpEntity<>(user, headers);


 ResponseEntity<String> response =
 restTemplate.exchange(
 "http://localhost:8080/users",
 HttpMethod. POST,
 entity,
 String. Class
 );

 */
