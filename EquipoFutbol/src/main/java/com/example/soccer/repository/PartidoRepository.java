package com.example.soccer.repository;

import com.example.soccer.model.Partido;
import org.springframework.data.jpa.repository.*;
import java.util.List;

public interface PartidoRepository extends JpaRepository<Partido, Long> {

    // 4) Obtener los resultados de todos los partidos indicando los nombres de los equipos
    // Retorna filas que no se mapean directamente a la entidad -> devolver List<Object[]>
    @Query(value =
            "SELECT p.id_partido, p.fecha, p.estadio, el.nombre AS nombre_local, ev.nombre AS nombre_visita, p.goles_local, p.goles_visita " +
                    "FROM partido p " +
                    "JOIN equipo el ON p.equipo_local = el.id_equipo " +
                    "JOIN equipo ev ON p.equipo_visita = ev.id_equipo",
            nativeQuery = true)
    List<Object[]> findResultadosConNombresEquipos();
}

