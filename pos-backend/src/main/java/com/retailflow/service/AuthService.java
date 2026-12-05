package com.retailflow.service;

import com.retailflow.exception.UserException;
import com.retailflow.payload.dto.UserDTO;
import com.retailflow.payload.response.AuthResponse;

public interface AuthService {
    AuthResponse login(String username, String password) throws UserException;
    AuthResponse signup(UserDTO req) throws UserException;

    void createPasswordResetToken(String email) throws UserException;
    void resetPassword(String token, String newPassword);
}
