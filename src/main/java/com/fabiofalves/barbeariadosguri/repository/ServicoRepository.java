package com.fabiofalves.barbeariadosguri.repository;

import com.fabiofalves.barbeariadosguri.model.Servico;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicoRepository extends JpaRepository<Servico, Long> {
}
