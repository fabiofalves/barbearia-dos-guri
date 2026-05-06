package com.fabiofalves.barbeariadosguri.repository;

import com.fabiofalves.barbeariadosguri.model.AgendamentoServico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface AgendamentoServicoRepository extends JpaRepository<AgendamentoServico, Long> {
}
