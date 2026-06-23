package com.company.hospital.application.validators;

@FunctionalInterface
public interface BusinessValidator<T> {

    void validate(T input);
}

