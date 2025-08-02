# Weather Forecast Aggregator - Design Document

## Overview
This document describes the architecture and design decisions for the Weather Forecast Aggregator project.

## Main Idea
This Java service loads weather data and forecasts from multiple providers, stores them, and later analyzes the forecasts against real observed values to evaluate the accuracy of each provider. The main database for storing and analyzing this data is Neo4j, enabling efficient relationship and time-series queries.

## Goals
- Aggregate weather forecasts from multiple providers
- Provide a unified API for clients
- Run as a containerized service (Docker)

## Architecture
- Java 21, Maven
- REST API (Spring Boot)
- Modular provider integration

## Components
- API Layer
- Aggregation Service
- Provider Clients
- Data Models

## Next Steps
- Define API endpoints
- Choose frameworks/libraries
- Implement provider clients

---
Add more details as the design evolves.

## Key Design Questions
1. What weather providers and forecast sources will be integrated initially?
2. What data model/schema will be used in Neo4j for weather, forecasts, and evaluation results?
3. How will real observed weather values be collected and validated?
4. What metrics and methods will be used to evaluate forecast accuracy?
5. What will the API contract look like (endpoints, request/response models)?
6. How will provider integrations be modularized and maintained?
7. What is the update frequency for loading new forecasts and real values?
8. How will error handling, retries, and data quality be managed?
9. What authentication/authorization is required for the API?
10. How will the service be deployed, monitored, and scaled in Docker?
