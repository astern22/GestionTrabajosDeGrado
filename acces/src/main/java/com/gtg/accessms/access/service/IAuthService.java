package com.gtg.accessms.access.service;

import com.gtg.accessms.access.dto.RegisterRequest;

public interface IAuthService {
    String register(RegisterRequest request);
}
