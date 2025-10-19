package com.example.soccer.repository;

import com.example.soccer.model.Equipo;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface EquipoRepository extends JpaRepository<Equipo, Long> {

    // 3) Obtener el número total de goles marcados por un equipo en todos sus partidos
    @Query(value =
            "SELECT ( " +
                    "  COALESCE((SELECT SUM(p.goles_local) FROM partido p WHERE p.equipo_local = :idEquipo),0) + " +
                    "  COALESCE((SELECT SUM(p.goles_visita) FROM partido p WHERE p.equipo_visita = :idEquipo),0) " +
                    ") as total",
            nativeQuery = true)
    Integer totalGolesPorEquipo(@Param("idEquipo") Long idEquipo);
}

