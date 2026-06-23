package com.company.hospital.application.usecases;

@FunctionalInterface
public interface UseCase<I, O> {

    O execute(I input);
}

