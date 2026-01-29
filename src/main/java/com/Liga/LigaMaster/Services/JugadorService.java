package com.Liga.LigaMaster.Services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.Liga.LigaMaster.Models.Equipo;
import com.Liga.LigaMaster.Models.HistorialEquipo;
import com.Liga.LigaMaster.Models.Jugador;
import com.Liga.LigaMaster.TaskRepository.EquipoRepository;
import com.Liga.LigaMaster.TaskRepository.HistorialEquipoRepository;
import com.Liga.LigaMaster.TaskRepository.JugadorRepository;

@Service
@Transactional
public class JugadorService {

    @Autowired
    private JugadorRepository jugadorRepository;

    @Autowired
    private EquipoRepository equipoRepository;

    @Autowired
    private HistorialEquipoRepository historialEquipoRepository;

    public List<Jugador> obtenerTodos() {
        return jugadorRepository.findAll();
    }

    public List<Equipo> obtenerTodosEquipos() {
        return equipoRepository.findAll();
    }

    public Optional<Jugador> buscarPorId(Long id) {
        return jugadorRepository.findById(id);
    }

    public Jugador registrarJugador(Jugador jugador, Long equipoId) {
        if (equipoId != null) {
            Optional<Equipo> equipo = equipoRepository.findById(equipoId);
            equipo.ifPresent(jugador::setEquipo);
        }
        return jugadorRepository.save(jugador);
    }

    public List<Jugador> buscarPorPosicion(String posicion) {
        return jugadorRepository.findByPosicionContainingIgnoreCase(posicion);
    }

    public Optional<Jugador> obtenerJugadorMasCaro() {
        return jugadorRepository.findJugadorMasCaro();
    }

    public List<Jugador> obtenerRankingPorValor() {
        return jugadorRepository.findAllOrderByValorMercadoDesc();
    }

    public List<HistorialEquipo> obtenerHistorialEquipos(Long jugadorId) {
        return historialEquipoRepository.findByJugadorIdOrderByFechaInicioDesc(jugadorId);
    }

    public List<Equipo> obtenerEquiposCarrera(Long jugadorId) {
        return historialEquipoRepository.findEquiposByJugadorId(jugadorId);
    }

    public void eliminarJugador(Long id) {
        jugadorRepository.deleteById(id);
    }
}
