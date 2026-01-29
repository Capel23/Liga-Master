package com.Liga.LigaMaster.TaskRepository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.Liga.LigaMaster.Models.Entrenador;

@Repository
public interface EntrenadorRepository extends JpaRepository<Entrenador, Long> {

    List<Entrenador> findByNombreContainingIgnoreCase(String nombre);

    List<Entrenador> findByNacionalidad(String nacionalidad);
}
