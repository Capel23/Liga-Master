package com.Liga.LigaMaster.TaskController;

import com.Liga.LigaMaster.Models.Equipo;
import com.Liga.LigaMaster.Models.HistorialEquipo;
import com.Liga.LigaMaster.Models.Jugador;
import com.Liga.LigaMaster.Services.JugadorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@Controller
public class JugadorController {

    @Autowired
    private JugadorService jugadorService;

    @GetMapping("/")
    public String index(Model model) {
        model.addAttribute("jugador", new Jugador());
        model.addAttribute("equipos", jugadorService.obtenerTodosEquipos());
        model.addAttribute("jugadores", jugadorService.obtenerTodos());
        return "index";
    }

    @PostMapping("/jugadores/registrar")
    public String registrarJugador(@ModelAttribute Jugador jugador, 
                                @RequestParam(required = false) Long equipoId,
                                Model model) {
        jugadorService.registrarJugador(jugador, equipoId);
        return "redirect:/";
    }

    @GetMapping("/jugadores/posicion")
    public String buscarPorPosicion(@RequestParam String posicion, Model model) {
        List<Jugador> jugadores = jugadorService.buscarPorPosicion(posicion);
        model.addAttribute("jugadores", jugadores);
        model.addAttribute("jugador", new Jugador());
        model.addAttribute("equipos", jugadorService.obtenerTodosEquipos());
        model.addAttribute("busqueda", "Jugadores en posicion: " + posicion);
        return "index";
    }

    @GetMapping("/jugadores/mas-caro")
    public String jugadorMasCaro(Model model) {
        Optional<Jugador> jugadorMasCaro = jugadorService.obtenerJugadorMasCaro();
        model.addAttribute("jugadorMasCaro", jugadorMasCaro.orElse(null));
        model.addAttribute("jugador", new Jugador());
        model.addAttribute("equipos", jugadorService.obtenerTodosEquipos());
        model.addAttribute("jugadores", jugadorService.obtenerTodos());
        return "index";
    }

    @GetMapping("/jugadores/{id}/historial")
    public String historialEquipos(@PathVariable Long id, Model model) {
        Optional<Jugador> jugador = jugadorService.buscarPorId(id);
        if (jugador.isPresent()) {
            List<HistorialEquipo> historial = jugadorService.obtenerHistorialEquipos(id);
            List<Equipo> equipos = jugadorService.obtenerEquiposCarrera(id);
            model.addAttribute("jugadorSeleccionado", jugador.get());
            model.addAttribute("historialEquipos", historial);
            model.addAttribute("equiposCarrera", equipos);
        }
        model.addAttribute("jugador", new Jugador());
        model.addAttribute("equipos", jugadorService.obtenerTodosEquipos());
        model.addAttribute("jugadores", jugadorService.obtenerTodos());
        return "index";
    }

    @PostMapping("/jugadores/{id}/eliminar")
    public String eliminarJugador(@PathVariable Long id) {
        jugadorService.eliminarJugador(id);
        return "redirect:/";
    }

    @GetMapping("/jugadores/ranking")
    public String rankingJugadores(Model model) {
        List<Jugador> jugadores = jugadorService.obtenerRankingPorValor();
        model.addAttribute("jugadores", jugadores);
        model.addAttribute("jugador", new Jugador());
        model.addAttribute("equipos", jugadorService.obtenerTodosEquipos());
        model.addAttribute("busqueda", "Ranking de jugadores por valor de mercado (de mayor a menor)");
        model.addAttribute("mostrarRanking", true);
        return "index";
    }
}
