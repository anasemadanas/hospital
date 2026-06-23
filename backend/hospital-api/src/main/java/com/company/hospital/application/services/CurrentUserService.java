package com.company.hospital.application.services;

import com.company.hospital.application.dto.CurrentUserResponse;

public interface CurrentUserService {

    CurrentUserResponse getCurrentUser();

    String getCurrentUsername();
}

