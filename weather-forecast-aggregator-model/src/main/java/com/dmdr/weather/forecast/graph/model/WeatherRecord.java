package com.dmdr.weather.forecast.graph.model;

import lombok.Data;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.GeneratedValue;

@Node
@Data
public class WeatherRecord {
    @Id
    @GeneratedValue
    private Long id;
    private String requestGMTDateTime;
    private String localDateTime;
    private String value;
    private String vendorName;
    private String locationName;
}
