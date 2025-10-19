package com.example.soccer.controller;

import com.example.soccer.model.Jugador;
import com.example.soccer.dto.ResultadoPartidoDTO;

import com.example.soccer.service.FootballService;
import com.example.soccer.repository.JugadorRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api")
public class FootballController {

    private final FootballService service;
    private final JugadorRepository jugadorRepo;

    public FootballController(FootballService service, JugadorRepository jugadorRepo) {
        this.service = service;
        this.jugadorRepo = jugadorRepo;
    }

    // --- Endpoints requeridos ---
    @GetMapping("/jugadores/equipo/{idEquipo}")
    public List<Jugador> jugadoresPorEquipo(@PathVariable Long idEquipo) {
        return service.obtenerJugadoresPorEquipo(idEquipo);
    }

    @GetMapping("/jugadores/goles")
    public List<Jugador> jugadoresConMasDe(@RequestParam("min") Integer min) {
        return service.obtenerJugadoresConMasDeXGoles(min);
    }

    @GetMapping("/equipos/{idEquipo}/goles/total")
    public Integer totalGolesEquipo(@PathVariable Long idEquipo) {
        return service.obtenerTotalGolesPorEquipo(idEquipo);
    }

    @GetMapping("/partidos/resultados")
    public List<ResultadoPartidoDTO> resultadosPartidos() {
        return service.obtenerResultadosConNombres();
    }

    // --- CRUD simple para Jugador ---
    @PostMapping("/jugadores")
    public Jugador crearJugador(@RequestBody Jugador jugador) {
        return jugadorRepo.save(jugador);
    }

    @GetMapping("/jugadores/{id}")
    public ResponseEntity<Jugador> obtenerJugador(@PathVariable Long id) {
        Optional<Jugador> j = jugadorRepo.findById(id);
        return j.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @PutMapping("/jugadores/{id}")
    public ResponseEntity<Jugador> actualizarJugador(@PathVariable Long id, @RequestBody Jugador jugador) {
        return jugadorRepo.findById(id).map(existing -> {
            jugador.setIdJugador(existing.getIdJugador()); // mantener id
            Jugador saved = jugadorRepo.save(jugador);
            return ResponseEntity.ok(saved);
        }).orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/jugadores/{id}")
    public ResponseEntity<Void> eliminarJugador(@PathVariable Long id) {
        if (jugadorRepo.existsById(id)) {
            jugadorRepo.deleteById(id);
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.notFound().build();
    }
}

