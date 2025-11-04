package com.plazoleta.autenticacion.domain.api;

public interface ILoginServicePort {
    String login(String correo, String clave);
}
