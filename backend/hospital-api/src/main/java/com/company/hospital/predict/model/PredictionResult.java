package com.company.hospital.predict.model;

public record PredictionResult(String requestId, String modelName, String resultJson) {}
