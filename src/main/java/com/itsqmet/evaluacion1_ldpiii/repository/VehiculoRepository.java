package com.itsqmet.evaluacion1_ldpiii.repository;

import com.itsqmet.evaluacion1_ldpiii.entidad.Vehiculo;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface VehiculoRepository extends JpaRepository<Vehiculo, Long> {

    List<Vehiculo> findByCategoriaAndUnidadesDisponiblesGreaterThan(String categoria, Integer unidades);

    List<Vehiculo> findByPrecioPorDiaBetweenOrderByPrecioPorDiaAsc(Double min, Double max);

    List<Vehiculo> findByModeloContainingIgnoreCase(String modelo);
}