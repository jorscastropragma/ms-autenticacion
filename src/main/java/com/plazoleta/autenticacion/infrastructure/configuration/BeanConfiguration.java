package com.plazoleta.autenticacion.infrastructure.configuration;

import com.plazoleta.autenticacion.domain.api.ILoginServicePort;
import com.plazoleta.autenticacion.domain.spi.ILoginAutenticacionPort;
import com.plazoleta.autenticacion.domain.usecase.LoginUseCase;
import com.plazoleta.autenticacion.infrastructure.out.jpa.adapter.LoginJpaAdapter;
import com.plazoleta.autenticacion.infrastructure.out.jpa.repository.IRolRepository;
import com.plazoleta.autenticacion.infrastructure.out.jpa.repository.IUsuarioRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.security.crypto.password.PasswordEncoder;

@Configuration
@RequiredArgsConstructor
public class BeanConfiguration {

    private final IUsuarioRepository iUsuarioRepository;
    private final IRolRepository rolRepository;
    private final JwtService jwtService;

    @Bean
    public PasswordEncoder passwordEncoder() {
        return new BCryptPasswordEncoder();
    }


    @Bean
    public ILoginAutenticacionPort loginAutenticacionPort(){
        return new LoginJpaAdapter(iUsuarioRepository,rolRepository,passwordEncoder(),jwtService);
    }

    @Bean
    public ILoginServicePort loginServicePort(){
        return new LoginUseCase(loginAutenticacionPort());
    }
}
