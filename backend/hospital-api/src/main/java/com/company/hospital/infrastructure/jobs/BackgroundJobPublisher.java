package com.company.hospital.infrastructure.jobs;
public interface BackgroundJobPublisher { void publish(String jobType,String correlationId,String payloadReference); }
