package com.plazoleta.autenticacion.domain.spi;

public interface ILoginAutenticacionPort {
    String autenticar(String correo, String clave);
}
