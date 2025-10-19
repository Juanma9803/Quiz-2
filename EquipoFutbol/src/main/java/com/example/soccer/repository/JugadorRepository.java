package com.example.soccer.repository;

import com.example.soccer.model.Jugador;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;
import java.util.List;

public interface JugadorRepository extends JpaRepository<Jugador, Long> {

    // 1) Obtener todos los jugadores de un equipo específico
    @Query(value = "SELECT * FROM jugador WHERE id_equipo = :idEquipo", nativeQuery = true)
    List<Jugador> findByEquipoId(@Param("idEquipo") Long idEquipo);

    // 2) Obtener los jugadores que han marcado más de X goles (sumando estadisticas_jugador)
    @Query(value =
            "SELECT j.* FROM jugador j " +
                    "JOIN estadistica_jugador e ON j.id_jugador = e.id_jugador " +
                    "GROUP BY j.id_jugador " +
                    "HAVING SUM(e.goles) > :minGoles",
            nativeQuery = true)
    List<Jugador> findJugadoresConMasDeXGoles(@Param("minGoles") Integer minGoles);
}

