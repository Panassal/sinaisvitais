package com.clinica.sinaisvitais.repository;

import com.clinica.sinaisvitais.model.Paciente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PacienteRepository extends JpaRepository<Paciente, Long> {
}