package com.techevent.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "patrocinadores")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Patrocinador {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre de la empresa es obligatorio")
    @Size(min = 2, max = 100, message = "La empresa debe tener entre 2 y 100 caracteres")
    @Column(nullable = false, length = 100)
    private String empresa;

    @NotBlank(message = "El sector es obligatorio")
    @Column(nullable = false)
    private String sector;

    @NotNull(message = "El monto de aporte es obligatorio")
    @DecimalMin(value = "0.01", message = "El monto de aporte debe ser mayor a 0")
    @Column(nullable = false)
    private Double montoAporte;

    @ManyToMany(fetch = FetchType.LAZY)
    @JoinTable(
        name = "patrocinador_evento",
        joinColumns = @JoinColumn(name = "patrocinador_id"),
        inverseJoinColumns = @JoinColumn(name = "evento_id")
    )
    @JsonIgnoreProperties({"patrocinadores", "ponente", "hibernateLazyInitializer"})
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Evento> eventos;
}
