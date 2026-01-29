package com.Liga.LigaMaster.TaskRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import com.Liga.LigaMaster.Models.Jugador;

@Repository
public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    List<Jugador> findByPosicion(String posicion);

    List<Jugador> findByPosicionContainingIgnoreCase(String posicion);

    @Query("SELECT j FROM Jugador j ORDER BY j.valorMercado DESC LIMIT 1")
    Optional<Jugador> findJugadorMasCaro();

    @Query("SELECT j FROM Jugador j ORDER BY j.valorMercado DESC")
    List<Jugador> findAllOrderByValorMercadoDesc();

    List<Jugador> findByNombreContainingIgnoreCase(String nombre);

    List<Jugador> findByEquipoId(Long equipoId);
}
