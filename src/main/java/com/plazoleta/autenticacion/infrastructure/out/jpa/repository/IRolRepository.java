package com.plazoleta.autenticacion.infrastructure.out.jpa.repository;

import com.plazoleta.autenticacion.infrastructure.out.jpa.entity.RolEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface IRolRepository extends JpaRepository<RolEntity, Long> {
}
