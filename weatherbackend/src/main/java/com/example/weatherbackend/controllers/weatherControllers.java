package com.example.weatherbackend.controllers;

import com.example.weatherbackend.Entities.WeatherData;
import com.example.weatherbackend.Services.WeatherServiceImpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/weatherbackend")
public class weatherControllers {

    @Autowired
    private WeatherServiceImpl weatherService;

    @GetMapping
    public WeatherData getWeather(@RequestParam String city) {
        return weatherService.getWeatherData(city);

    }
}
