package com.Liga.LigaMaster.TaskRepository;

import java.time.LocalDateTime;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Liga.LigaMaster.Models.Partido;

@Repository
public interface PartidoRepository extends JpaRepository<Partido, Long> {

    List<Partido> findByEquipoLocalIdOrEquipoVisitanteId(Long equipoLocalId, Long equipoVisitanteId);

    List<Partido> findByFechaBetween(LocalDateTime fechaInicio, LocalDateTime fechaFin);
}
