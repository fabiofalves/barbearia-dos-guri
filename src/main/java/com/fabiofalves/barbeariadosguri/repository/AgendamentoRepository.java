package com.fabiofalves.barbeariadosguri.repository;

import com.fabiofalves.barbeariadosguri.model.Agendamento;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgendamentoRepository extends JpaRepository<Agendamento, Long> {
}
