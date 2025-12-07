package com.restTemplate;

import com.restTemplate.Model.WeatherInfo;
import com.restTemplate.Model.WeatherResponseAPI;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.List;
import java.util.Optional;

@Service
public class WeatherService {

    @Autowired
    RestTemplate restTemplate;
    @Value("${weather.api.key}")
    private String apiKey;

    @Value("${weather.api.url}")
    private String apiUrl;

    public WeatherInfo getWeatherByCity(String city) {
         String url = apiUrl+"?q="+city+"&appid="+apiKey;
        //System.out.println(url);
        WeatherResponseAPI WeatherResponse = restTemplate.getForObject(url, WeatherResponseAPI.class);
       // System.out.println(WeatherResponse);
        WeatherInfo weatherInfo = new WeatherInfo();
        weatherInfo.setCityName(WeatherResponse.getName());
        weatherInfo.setTemp(WeatherResponse.getMain().getTemp());
        weatherInfo.setHumidity(WeatherResponse.getMain().getHumidity());
        weatherInfo.setSpeed(WeatherResponse.getWind().getSpeed());
        weatherInfo.setDescription(WeatherResponse.getWeather().get(0).getDescription());
        //System.out.println(weatherInfo);
        return weatherInfo;
    }
}

