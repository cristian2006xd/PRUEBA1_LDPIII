package com.itsqmet.evaluacion1_ldpiii.entidad;

import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Data;

@Entity
@Table(name = "vehiculos")
@Data
public class Vehiculo {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; // [cite: 11]

    @NotBlank(message = "El modelo es obligatorio")
    @Size(min = 3, max = 100, message = "Debe tener entre 3 y 100 caracteres")
    private String modelo; // [cite: 12]

    @NotBlank(message = "La categoría es obligatoria")
    private String categoria; // [cite: 13]

    @Size(max = 255, message = "Máximo 255 caracteres")
    private String descripcion; // [cite: 14]

    @NotNull(message = "El precio es obligatorio")
    @DecimalMin(value = "0.01", message = "Debe ser mayor a 0")
    private Double precioPorDia; // [cite: 15]

    @NotNull(message = "Las unidades son obligatorias")
    @Min(value = 0, message = "Debe ser mayor o igual a 0")
    private Integer unidadesDisponibles; // [cite: 16]
}