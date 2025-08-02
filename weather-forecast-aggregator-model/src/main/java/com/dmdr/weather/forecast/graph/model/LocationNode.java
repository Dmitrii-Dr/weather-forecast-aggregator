package com.dmdr.weather.forecast.graph.model;

import lombok.Data;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import java.util.List;

@Node
@Data
public class LocationNode {
    @Id
    @GeneratedValue
    private Long id;
    private String locationName;
    @Relationship(type = "CURRENT_WEATHER")
    private List<WeatherRecord> currentWeather;
    @Relationship(type = "FORECAST_WEATHER")
    private List<WeatherForecastRecord> forecastWeather;
}
