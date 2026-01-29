package com.Liga.LigaMaster.TaskRepository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Liga.LigaMaster.Models.Equipo;

@Repository
public interface EquipoRepository extends JpaRepository<Equipo, Long> {

    Optional<Equipo> findByNombre(String nombre);

    List<Equipo> findByNombreContainingIgnoreCase(String nombre);

    List<Equipo> findByCiudad(String ciudad);
}
