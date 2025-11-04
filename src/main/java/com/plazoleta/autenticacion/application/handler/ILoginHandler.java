package com.plazoleta.autenticacion.application.handler;


import com.plazoleta.autenticacion.application.dto.LoginRequest;
import com.plazoleta.autenticacion.application.dto.LoginResponse;

public interface ILoginHandler {
    LoginResponse login(LoginRequest loginRequest);
}
