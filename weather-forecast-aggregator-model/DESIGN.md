# Weather Data Graph Model Design

This document describes the graph model entities and their relationships for a weather data storage system using Neo4j. Use this as a prompt for generating model entities.

## Entities (Nodes)

### 1. YearNode
- **Description:** Represents a calendar year.
- **Properties:** `year: int`
- **Relationships:**  
  - `MONTHS` (outgoing): Connects to multiple `MonthNode` instances.

### 2. MonthNode
- **Description:** Represents a month within a year.
- **Properties:** `monthName: String`, `year: int`
- **Relationships:**  
  - `days` (outgoing): Connects to multiple `DayNode` instances.  
  - `MONTHS` (incoming): Linked from a `YearNode`.

### 3. DayNode
- **Description:** Represents a specific day.
- **Properties:** `dayDate: String` (format "yyyy-MM-dd")
- **Relationships:**  
  - `current_weather` (outgoing): Connects to multiple `WeatherRecord` instances.  
  - `forecast_weather` (outgoing): Connects to multiple `WeatherForecastRecord` instances.

### 4. WeatherRecord
- **Description:** Actual weather data for a specific time and location.
- **Properties:**  
  - `requestGMTDateTime: String`  
  - `localDateTime: String`  
  - `value: String`  
  - `vendorName: String`  
  - `locationName: String`
- **Relationships:**  
  - `current_weather` (incoming): Linked from `DayNode`, `VendorNode`, and `LocationNode`.

### 5. WeatherForecastRecord
- **Description:** Forecasted weather value.
- **Properties:**  
  - `forecastRequestGMTDateTime: String`  
  - `forecastRequestLocalDateTime: String`  
  - `forecastTargetLocalDateTime: String`  
  - `vendorName: String`  
  - `locationName: String`  
  - `value: String`
- **Relationships:**  
  - `forecast_weather` (incoming): Linked from `DayNode`, `VendorNode`, and `LocationNode`.

### 6. VendorNode
- **Description:** Weather data provider.
- **Properties:** `vendorName: String`
- **Relationships:**  
  - `current_weather` (outgoing): Connects to multiple `WeatherRecord` instances.  
  - `forecast_weather` (outgoing): Connects to multiple `WeatherForecastRecord` instances.

### 7. LocationNode
- **Description:** Geographical location.
- **Properties:** `locationName: String`
- **Relationships:**  
  - `current_weather` (outgoing): Connects to multiple `WeatherRecord` instances.  
  - `forecast_weather` (outgoing): Connects to multiple `WeatherForecastRecord` instances.

### 8. CountryNode
- **Description:** Country grouping locations.
- **Properties:** `countryName: String`
- **Relationships:**  
  - `locations` (outgoing): Connects to multiple `LocationNode` instances.

### 9. WeatherDataNode
- **Description:** Collection of weather records.
- **Properties:** `weatherData: List<WeatherRecord>`
- **Relationships:** None specified.

---

## Relationships (Edges)

- **YearNode** → `MONTHS` → **MonthNode**
- **MonthNode** → `days` → **DayNode**
- **DayNode** → `current_weather` → **WeatherRecord**
- **DayNode** → `forecast_weather` → **WeatherForecastRecord**
- **VendorNode** → `current_weather` → **WeatherRecord**
- **VendorNode** → `forecast_weather` → **WeatherForecastRecord**
- **LocationNode** → `current_weather` → **WeatherRecord**
- **LocationNode** → `forecast_weather` → **WeatherForecastRecord**
- **CountryNode** → `locations` → **LocationNode**

---

## Design Notes

- All nodes inherit from `AbstractNode`, which provides a unique identifier (`uniqueNodeId`).
- Relationships are bidirectional where appropriate, allowing traversal from both ends.
- Weather data is organized hierarchically: Year → Month → Day → Weather/Forecast Records.
- Vendors and Locations are linked to weather records for provenance and geospatial queries.
- Countries group locations for broader geographic queries.