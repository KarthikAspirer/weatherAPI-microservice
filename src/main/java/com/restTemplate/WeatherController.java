package com.restTemplate;

import com.restTemplate.Model.WeatherInfo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/weather")
public class WeatherController {
    @Autowired
    WeatherService weatherService;

    @GetMapping("/{city}")
    //http://localhost:8081/weather/Chennai
    public ResponseEntity<WeatherInfo> getWeather(@PathVariable String city) {
        WeatherInfo info = weatherService.getWeatherByCity(city);
            if (info == null) {
                return ResponseEntity.notFound().build();
            }
        return ResponseEntity.ok(info);
    }
}
