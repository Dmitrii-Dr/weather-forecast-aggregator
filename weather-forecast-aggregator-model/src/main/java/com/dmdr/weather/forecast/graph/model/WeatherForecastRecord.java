package com.dmdr.weather.forecast.graph.model;

import lombok.Data;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.GeneratedValue;

@Node
@Data
public class WeatherForecastRecord {
    @Id
    @GeneratedValue
    private Long id;
    private String forecastRequestGMTDateTime;
    private String forecastRequestLocalDateTime;
    private String forecastTargetLocalDateTime;
    private String vendorName;
    private String locationName;
    private String value;
}
