package com.Liga.LigaMaster.TaskRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.Liga.LigaMaster.Models.Equipo;
import com.Liga.LigaMaster.Models.HistorialEquipo;
import com.Liga.LigaMaster.Models.Jugador;

@Repository
public interface HistorialEquipoRepository extends JpaRepository<HistorialEquipo, Long> {

    List<HistorialEquipo> findByJugadorId(Long jugadorId);

    List<HistorialEquipo> findByJugadorIdOrderByFechaInicioDesc(Long jugadorId);

    @Query("SELECT h.equipo FROM HistorialEquipo h WHERE h.jugador.id = :jugadorId")
    List<Equipo> findEquiposByJugadorId(@Param("jugadorId") Long jugadorId);

    List<HistorialEquipo> findByJugador(Jugador jugador);
}
