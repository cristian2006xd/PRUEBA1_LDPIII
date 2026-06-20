package com.itsqmet.evaluacion1_ldpiii.controller;

import com.itsqmet.evaluacion1_ldpiii.entidad.Vehiculo;
import com.itsqmet.evaluacion1_ldpiii.repository.VehiculoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/vehiculos")
@CrossOrigin(origins = "*")
public class VehiculoController {

    @Autowired
    private VehiculoRepository repository;

    @PostMapping
    public Vehiculo crear(@RequestBody Vehiculo vehiculo) {
        return repository.save(vehiculo);
    }

    @GetMapping
    public List<Vehiculo> listar() {
        return repository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Vehiculo> obtenerPorId(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PutMapping("/{id}")
    public ResponseEntity<Vehiculo> actualizar(@PathVariable Long id, @RequestBody Vehiculo detalles) {
        return repository.findById(id).map(vehiculo -> {
            vehiculo.setModelo(detalles.getModelo());
            vehiculo.setCategoria(detalles.getCategoria());
            vehiculo.setDescripcion(detalles.getDescripcion());
            vehiculo.setPrecioPorDia(detalles.getPrecioPorDia());
            vehiculo.setUnidadesDisponibles(detalles.getUnidadesDisponibles());
            return ResponseEntity.ok(repository.save(vehiculo));
        }).orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> eliminar(@PathVariable Long id) {
        if (!repository.existsById(id)) return ResponseEntity.notFound().build();
        repository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/filtrar")
    public List<Vehiculo> filtrar(@RequestParam String cat, @RequestParam Integer min) {
        return repository.findByCategoriaAndUnidadesDisponiblesGreaterThan(cat, min);
    }

    @GetMapping("/filtrar/categoria-stock")
    public List<Vehiculo> filtrarPorCategoriaYStock(@RequestParam String cat, @RequestParam Integer min) {
        return repository.findByCategoriaAndUnidadesDisponiblesGreaterThan(cat, min);
    }

    @GetMapping("/filtrar/precio")
    public List<Vehiculo> filtrarPorPrecio(@RequestParam Double min, @RequestParam Double max) {
        return repository.findByPrecioPorDiaBetweenOrderByPrecioPorDiaAsc(min, max);
    }

    @GetMapping("/filtrar/modelo")
    public List<Vehiculo> filtrarPorModelo(@RequestParam String modelo) {
        return repository.findByModeloContainingIgnoreCase(modelo);
    }
}