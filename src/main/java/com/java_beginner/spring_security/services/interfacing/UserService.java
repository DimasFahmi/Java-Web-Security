package com.java_beginner.spring_security.services.interfacing;

import com.java_beginner.spring_security.data_transfer_object.request.registered.RegisterRequest;

public interface UserService {
    void registerUser(RegisterRequest request);
}
