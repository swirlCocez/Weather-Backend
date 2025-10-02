package com.example.weatherbackend.Services;

import com.example.weatherbackend.Entities.SearchHistory;
import com.example.weatherbackend.Entities.WeatherData;
import com.example.weatherbackend.Repositories.HistoryRepository;
import com.fasterxml.jackson.databind.JsonNode;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.beans.factory.annotation.Value;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;


@Service
@RequiredArgsConstructor
public class WeatherServiceImpl {

    @Autowired
    private final RestTemplate restTemplate;

    @Autowired
    private final HistoryRepository searchHistoryrepository;

    @Value("${openweathermap.api.key}")
    private  String key;

    @Value("${openweathermap.api.url}")
    private  String url;

    public WeatherData getWeatherData(String city){
        SearchHistory searchHistory = new SearchHistory();
        searchHistory.setCity(city);
        searchHistory.setTimestamp(System.currentTimeMillis());

        String currentweatherurl= String.format("%s/weather?q=%s&units=metric&appid=%s", url,city,key);
        JsonNode currentweatherjson = restTemplate.getForObject(currentweatherurl, JsonNode.class);

        searchHistory.setTemperature(currentweatherjson.path("main").path("temp").asDouble());

        WeatherData weatherData = new WeatherData();
        weatherData.setCity(currentweatherjson.path("main").path("city").asText());
        weatherData.setTemperature(currentweatherjson.path("main").path("temp").asDouble());
        weatherData.setHumidity(currentweatherjson.path("main").path("humidity").asInt());
        weatherData.setWindSpeed(currentweatherjson.path("main").path("wind_speed").asDouble());

        JsonNode weatherarr=currentweatherjson.path("weather");
        if(weatherarr.isArray() && !weatherarr.isEmpty()){
            JsonNode weather=weatherarr.get(0);
            weatherData.setDescription(weather.path("description").asText());
            weatherData.setIcon(weather.path("icon").asText());
        }

        String forecast=String.format("%s/forecast?=q=%s&units=metric&appid=%s", url,city,key);
        JsonNode forecastjson = restTemplate.getForObject(forecast, JsonNode.class);
        if(forecast!=null && forecastjson.has("list")){
            List<WeatherData.forecast> forecastlist=new ArrayList<>();
            Set<String> addeddays=new HashSet<>();
            for (JsonNode node : forecastjson.get("list")) {
                String dateText=node.path("dt_txt").asText();
                String dateonly=dateText.split(" ")[0];

                if(!addeddays.contains(dateonly)){
                    WeatherData.forecast forecasts=new WeatherData.forecast();
                    forecasts.setDate(dateonly);
                    forecasts.setTemperature(node.path("main").path("temp").asDouble());

                    JsonNode weatherarr2=node.path("weather");
                    if(weatherarr2.isArray() && !weatherarr2.isEmpty()){
                        JsonNode weather=weatherarr2.get(0);
                        forecasts.setDescription(weather.path("description").asText());
                        forecasts.setIcon(weather.path("icon").asText());
                    }

                    forecastlist.add(forecasts);
                    addeddays.add(dateonly);
                }
                if(forecastlist.size()>6){
                    break;
                }
            }
            weatherData.setForecast(forecastlist.toArray(new WeatherData.forecast[0]));
        }
        searchHistoryrepository.save(searchHistory);
        return weatherData;
    }

}
