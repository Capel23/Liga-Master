package com.Liga.LigaMaster.TaskRepository;

import com.Liga.LigaMaster.Models.Contrato;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ContratoRepository extends JpaRepository<Contrato, Long> {
}
