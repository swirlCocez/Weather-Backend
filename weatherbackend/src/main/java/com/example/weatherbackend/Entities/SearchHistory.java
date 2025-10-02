package com.example.weatherbackend.Entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Entity
@Data
public class SearchHistory {
    @Id
    private long id;
    private String city;
    private long timestamp;
    private  double temperature;

}
