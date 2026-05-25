
package com.gpcet.weatherapi;

import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

@RestController
public class WeatherController {

    @GetMapping("/weather/{city}")
    public String getWeather(@PathVariable String city) {

        String apiKey = "432e9fb5c9b2343aeb732749865e1ff2";

        String url = "https://api.openweathermap.org/data/2.5/weather?q="
                + city + "&appid=" + apiKey + "&units=metric";

        RestTemplate restTemplate = new RestTemplate();

        return restTemplate.getForObject(url, String.class);
    }
}