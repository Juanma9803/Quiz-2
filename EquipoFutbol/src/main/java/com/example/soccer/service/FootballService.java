package com.example.soccer.service;

import com.example.soccer.dto.ResultadoPartidoDTO;
import com.example.soccer.model.Jugador;
import com.example.soccer.repository.*;
import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class FootballService {

    private final JugadorRepository jugadorRepo;
    private final EquipoRepository equipoRepo;
    private final PartidoRepository partidoRepo;

    public FootballService(JugadorRepository jugadorRepo, EquipoRepository equipoRepo, PartidoRepository partidoRepo) {
        this.jugadorRepo = jugadorRepo;
        this.equipoRepo = equipoRepo;
        this.partidoRepo = partidoRepo;
    }

    // Obtener jugadores por equipo
    public List<Jugador> obtenerJugadoresPorEquipo(Long idEquipo) {
        return jugadorRepo.findByEquipoId(idEquipo);
    }

    // Obtener jugadores con más de X goles
    public List<Jugador> obtenerJugadoresConMasDeXGoles(Integer minGoles) {
        return jugadorRepo.findJugadoresConMasDeXGoles(minGoles);
    }

    // Total de goles por equipo
    public Integer obtenerTotalGolesPorEquipo(Long idEquipo) {
        return equipoRepo.totalGolesPorEquipo(idEquipo);
    }

    // ✅ Método corregido para obtener los resultados de partidos con manejo seguro de fechas
    public List<ResultadoPartidoDTO> obtenerResultadosConNombres() {
        List<Object[]> rows = partidoRepo.findResultadosConNombresEquipos();
        List<ResultadoPartidoDTO> resultados = new ArrayList<>();

        for (Object[] r : rows) {
            try {
                ResultadoPartidoDTO dto = new ResultadoPartidoDTO();
                dto.setIdPartido(((Number) r[0]).longValue());

                // --- Manejo seguro del tipo de fecha ---
                Object fechaObj = r[1];
                if (fechaObj instanceof java.sql.Date) {
                    dto.setFecha(((java.sql.Date) fechaObj).toLocalDate());
                } else if (fechaObj instanceof java.sql.Timestamp) {
                    dto.setFecha(((java.sql.Timestamp) fechaObj).toLocalDateTime().toLocalDate());
                } else if (fechaObj instanceof java.util.Date) {
                    dto.setFecha(((java.util.Date) fechaObj).toInstant()
                            .atZone(java.time.ZoneId.systemDefault())
                            .toLocalDate());
                } else {
                    dto.setFecha(null);
                }

                dto.setEstadio((String) r[2]);
                dto.setNombreLocal((String) r[3]);
                dto.setNombreVisita((String) r[4]);
                dto.setGolesLocal(r[5] == null ? 0 : ((Number) r[5]).intValue());
                dto.setGolesVisita(r[6] == null ? 0 : ((Number) r[6]).intValue());

                resultados.add(dto);

            } catch (Exception e) {
                System.err.println("⚠️ Error procesando fila del resultado: " + Arrays.toString(r));
                e.printStackTrace();
            }
        }

        return resultados;
    }
}


