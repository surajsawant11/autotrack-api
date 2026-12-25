
package com.autotrack_api.service;

import com.autotrack_api.dto.LoginRequest;
import com.autotrack_api.dto.LoginResponse;

public interface AuthService {

    LoginResponse login(LoginRequest request);
}
