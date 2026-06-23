package com.company.hospital.predict.model;

public record PredictionRequest(String id, String modelName, String payload) {}
