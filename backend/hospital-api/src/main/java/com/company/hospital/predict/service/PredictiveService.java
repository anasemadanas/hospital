package com.company.hospital.predict.service;

import com.company.hospital.predict.model.PredictionRequest;
import com.company.hospital.predict.model.PredictionResult;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class PredictiveService {
    public PredictionResult predict(PredictionRequest request) {
        // stub: echo back payload as result
        String result = "{\"prediction\":\"stub\",\"input\":\"" + request.payload() + "\"}";
        return new PredictionResult(request.id(), request.modelName(), result);
    }
}
