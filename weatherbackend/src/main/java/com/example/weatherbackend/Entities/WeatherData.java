package com.example.weatherbackend.Entities;

import jakarta.persistence.Entity;
import lombok.Data;

@Data
public class WeatherData {
    private String city;
    private String description;
    private double temperature;
    private double windSpeed;
    private int humidity;
    private String icon;
    public forecast[] forecast;

    @Data
    public static class forecast {
        private String date;
        private String description;
        private double temperature;
        private String icon;

    }


}
