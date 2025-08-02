package com.dmdr.weather.forecast.graph.model;

import lombok.Data;
import org.springframework.data.neo4j.core.schema.Node;
import org.springframework.data.neo4j.core.schema.Relationship;
import org.springframework.data.neo4j.core.schema.Id;
import org.springframework.data.neo4j.core.schema.GeneratedValue;
import java.util.List;

@Node
@Data
public class MonthNode {
    @Id
    @GeneratedValue
    private Long id;
    private String monthName;
    private int year;
    @Relationship(type = "DAYS")
    private List<DayNode> days;
}
