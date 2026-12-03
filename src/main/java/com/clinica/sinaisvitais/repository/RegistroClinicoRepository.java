package com.clinica.sinaisvitais.repository;

import com.clinica.sinaisvitais.model.RegistroClinico;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface RegistroClinicoRepository extends JpaRepository<RegistroClinico, Long> {
    List<RegistroClinico> findByPacienteId(Long pacienteId);
}