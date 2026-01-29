package com.Liga.LigaMaster.Services;

import java.math.BigDecimal;
import java.time.LocalDate;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.Liga.LigaMaster.Models.Equipo;
import com.Liga.LigaMaster.Models.HistorialEquipo;
import com.Liga.LigaMaster.Models.Jugador;
import com.Liga.LigaMaster.TaskRepository.EquipoRepository;
import com.Liga.LigaMaster.TaskRepository.HistorialEquipoRepository;
import com.Liga.LigaMaster.TaskRepository.JugadorRepository;

@Component
public class DataInitializer implements CommandLineRunner {

    @Autowired
    private EquipoRepository equipoRepository;

    @Autowired
    private JugadorRepository jugadorRepository;

    @Autowired
    private HistorialEquipoRepository historialEquipoRepository;

    @Override
    public void run(String... args) throws Exception {
        // Solo insertar si no hay datos
        if (equipoRepository.count() == 0) {
            inicializarDatos();
        }
    }

    private void inicializarDatos() {
        // Crear equipos
        Equipo realMadrid = new Equipo();
        realMadrid.setNombre("Real Madrid");
        realMadrid.setEstadio("Santiago Bernabeu");
        realMadrid.setCiudad("Madrid");
        realMadrid = equipoRepository.save(realMadrid);

        Equipo barcelona = new Equipo();
        barcelona.setNombre("FC Barcelona");
        barcelona.setEstadio("Spotify Camp Nou");
        barcelona.setCiudad("Barcelona");
        barcelona = equipoRepository.save(barcelona);

        Equipo sevilla = new Equipo();
        sevilla.setNombre("Sevilla FC");
        sevilla.setEstadio("Ramon Sanchez-Pizjuan");
        sevilla.setCiudad("Sevilla");
        sevilla = equipoRepository.save(sevilla);

        Equipo betis = new Equipo();
        betis.setNombre("Real Betis");
        betis.setEstadio("Benito Villamarin");
        betis.setCiudad("Sevilla");
        betis = equipoRepository.save(betis);

        Equipo atletico = new Equipo();
        atletico.setNombre("Atletico de Madrid");
        atletico.setEstadio("Civitas Metropolitano");
        atletico.setCiudad("Madrid");
        atletico = equipoRepository.save(atletico);

        Equipo manchester = new Equipo();
        manchester.setNombre("Manchester City");
        manchester.setEstadio("Etihad Stadium");
        manchester.setCiudad("Manchester");
        manchester = equipoRepository.save(manchester);

        Equipo psg = new Equipo();
        psg.setNombre("Paris Saint-Germain");
        psg.setEstadio("Parc des Princes");
        psg.setCiudad("Paris");
        psg = equipoRepository.save(psg);

        Equipo bayern = new Equipo();
        bayern.setNombre("Bayern Munich");
        bayern.setEstadio("Allianz Arena");
        bayern.setCiudad("Munich");
        bayern = equipoRepository.save(bayern);

        // Crear jugadores - Real Madrid
        Jugador mbappe = crearJugador("Kylian Mbappe", "Delantero Centro", 9, new BigDecimal("180000000"), realMadrid);
        Jugador vinicius = crearJugador("Vinicius Jr", "Extremo Izquierdo", 7, new BigDecimal("150000000"), realMadrid);
        Jugador bellingham = crearJugador("Jude Bellingham", "Mediocampista Ofensivo", 5, new BigDecimal("120000000"), realMadrid);
        crearJugador("Thibaut Courtois", "Portero", 1, new BigDecimal("35000000"), realMadrid);

        // Crear jugadores - Barcelona
        Jugador raphinha = crearJugador("Raphinha", "Extremo Derecho", 11, new BigDecimal("70000000"), barcelona);
        Jugador yamal = crearJugador("Lamine Yamal", "Extremo Derecho", 19, new BigDecimal("150000000"), barcelona);
        crearJugador("Pedri", "Mediocampista Central", 8, new BigDecimal("100000000"), barcelona);
        Jugador lewandowski = crearJugador("Robert Lewandowski", "Delantero Centro", 9, new BigDecimal("15000000"), barcelona);

        // Crear jugadores - Sevilla FC
        Jugador alexis = crearJugador("Alexis Sanchez", "Delantero Centro", 7, new BigDecimal("3000000"), sevilla);
        crearJugador("Isaac Romero", "Delantero Centro", 9, new BigDecimal("15000000"), sevilla);
        Jugador azpilicueta = crearJugador("Cesar Azpilicueta", "Defensa Central", 2, new BigDecimal("2000000"), sevilla);
        crearJugador("Batista Mendy", "Mediocampista Defensivo", 6, new BigDecimal("5000000"), sevilla);

        // Crear jugadores - Real Betis
        Jugador isco = crearJugador("Isco Alarcon", "Mediocampista Ofensivo", 22, new BigDecimal("5000000"), betis);
        crearJugador("Ayoze Perez", "Delantero Centro", 17, new BigDecimal("8000000"), betis);
        Jugador loCelso = crearJugador("Giovani Lo Celso", "Mediocampista Central", 21, new BigDecimal("20000000"), betis);

        // Crear jugadores - Atletico de Madrid
        Jugador griezmann = crearJugador("Antoine Griezmann", "Mediocampista Ofensivo", 7, new BigDecimal("20000000"), atletico);
        Jugador julian = crearJugador("Julian Alvarez", "Delantero Centro", 19, new BigDecimal("90000000"), atletico);
        crearJugador("Jan Oblak", "Portero", 13, new BigDecimal("30000000"), atletico);

        // Crear jugadores - Manchester City
        Jugador haaland = crearJugador("Erling Haaland", "Delantero Centro", 9, new BigDecimal("180000000"), manchester);
        crearJugador("Kevin De Bruyne", "Mediocampista Ofensivo", 17, new BigDecimal("45000000"), manchester);
        crearJugador("Phil Foden", "Extremo Izquierdo", 47, new BigDecimal("110000000"), manchester);

        // Crear jugadores - PSG
        Jugador dembele = crearJugador("Ousmane Dembele", "Extremo Derecho", 10, new BigDecimal("60000000"), psg);
        crearJugador("Achraf Hakimi", "Lateral Derecho", 2, new BigDecimal("65000000"), psg);
        crearJugador("Gianluigi Donnarumma", "Portero", 99, new BigDecimal("40000000"), psg);

        // Crear jugadores - Bayern Munich
        Jugador kane = crearJugador("Harry Kane", "Delantero Centro", 9, new BigDecimal("100000000"), bayern);
        crearJugador("Jamal Musiala", "Mediocampista Ofensivo", 42, new BigDecimal("130000000"), bayern);
        crearJugador("Alphonso Davies", "Lateral Izquierdo", 19, new BigDecimal("70000000"), bayern);

        // Crear historiales de equipos (carrera de jugadores)
        // Mbappe: Monaco -> PSG -> Real Madrid
        crearHistorial(mbappe, psg, LocalDate.of(2017, 8, 1), LocalDate.of(2024, 6, 30));
        
        // Lewandowski: Dortmund -> Bayern -> Barcelona
        crearHistorial(lewandowski, bayern, LocalDate.of(2014, 7, 1), LocalDate.of(2022, 6, 30));
        
        // Griezmann: Real Sociedad -> Atletico -> Barcelona -> Atletico
        crearHistorial(griezmann, barcelona, LocalDate.of(2019, 7, 1), LocalDate.of(2021, 8, 31));
        
        // Julian Alvarez: River Plate -> Manchester City -> Atletico
        crearHistorial(julian, manchester, LocalDate.of(2022, 7, 1), LocalDate.of(2024, 8, 15));
        
        // Alexis Sanchez: Barcelona -> Arsenal -> Manchester United -> Inter -> Marseille -> Sevilla
        crearHistorial(alexis, barcelona, LocalDate.of(2011, 7, 1), LocalDate.of(2014, 7, 10));
        
        // Azpilicueta: Chelsea -> Sevilla
        crearHistorial(azpilicueta, barcelona, LocalDate.of(2006, 1, 1), LocalDate.of(2010, 6, 30));
        
        // Isco: Real Madrid -> Sevilla -> Betis
        crearHistorial(isco, realMadrid, LocalDate.of(2013, 6, 1), LocalDate.of(2022, 6, 30));
        crearHistorial(isco, sevilla, LocalDate.of(2022, 8, 1), LocalDate.of(2023, 5, 30));
        
        // Lo Celso: PSG -> Betis -> Tottenham -> Betis
        crearHistorial(loCelso, psg, LocalDate.of(2016, 7, 1), LocalDate.of(2018, 6, 30));
        
        // Dembele: Dortmund -> Barcelona -> PSG
        crearHistorial(dembele, barcelona, LocalDate.of(2017, 8, 1), LocalDate.of(2023, 6, 30));
        
        // Kane: Tottenham -> Bayern
        crearHistorial(kane, atletico, LocalDate.of(2004, 7, 1), LocalDate.of(2009, 6, 30));
        
        // Raphinha: Leeds -> Barcelona
        crearHistorial(raphinha, manchester, LocalDate.of(2020, 10, 1), LocalDate.of(2022, 7, 1));
        
        // Bellingham: Dortmund -> Real Madrid
        crearHistorial(bellingham, bayern, LocalDate.of(2020, 7, 1), LocalDate.of(2023, 6, 14));
        
        // Haaland: Dortmund -> Manchester City
        crearHistorial(haaland, bayern, LocalDate.of(2020, 1, 1), LocalDate.of(2022, 6, 30));

        System.out.println("Datos de ejemplo inicializados correctamente!");
    }

    private Jugador crearJugador(String nombre, String posicion, Integer dorsal, BigDecimal valor, Equipo equipo) {
        Jugador jugador = new Jugador();
        jugador.setNombre(nombre);
        jugador.setPosicion(posicion);
        jugador.setDorsal(dorsal);
        jugador.setValorMercado(valor);
        jugador.setEquipo(equipo);
        return jugadorRepository.save(jugador);
    }

    private void crearHistorial(Jugador jugador, Equipo equipo, LocalDate fechaInicio, LocalDate fechaFin) {
        HistorialEquipo historial = new HistorialEquipo();
        historial.setJugador(jugador);
        historial.setEquipo(equipo);
        historial.setFechaInicio(fechaInicio);
        historial.setFechaFin(fechaFin);
        historialEquipoRepository.save(historial);
    }
}
