package com.techevent.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "eventos")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Evento {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @NotBlank(message = "El nombre del evento es obligatorio")
    @Size(min = 5, max = 150, message = "El nombre debe tener entre 5 y 150 caracteres")
    @Column(nullable = false, length = 150)
    private String nombre;

    @NotBlank(message = "El tipo del evento es obligatorio")
    @Column(nullable = false)
    private String tipo;

    @NotBlank(message = "La fecha del evento es obligatoria")
    @Column(nullable = false)
    private String fecha;

    @NotNull(message = "La capacidad es obligatoria")
    @Min(value = 1, message = "La capacidad debe ser mayor a 0")
    @Column(nullable = false)
    private Integer capacidad;

    @ManyToOne(fetch = FetchType.EAGER)
    @JoinColumn(name = "ponente_id", nullable = false)
    @JsonIgnoreProperties({"perfilPonente", "eventos", "hibernateLazyInitializer"})
    private Ponente ponente;

    @ManyToMany(mappedBy = "eventos", fetch = FetchType.LAZY)
    @JsonIgnoreProperties({"eventos", "hibernateLazyInitializer"})
    @ToString.Exclude
    @EqualsAndHashCode.Exclude
    private List<Patrocinador> patrocinadores;
}
