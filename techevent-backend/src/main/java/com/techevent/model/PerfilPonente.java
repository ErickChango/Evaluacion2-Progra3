package com.techevent.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import jakarta.persistence.*;
import jakarta.validation.constraints.Size;
import lombok.*;

@Entity
@Table(name = "perfiles_ponente")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PerfilPonente {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Size(max = 500, message = "La biografía no puede superar los 500 caracteres")
    @Column(length = 500)
    private String biografia;

    @Size(max = 255, message = "El LinkedIn no puede superar los 255 caracteres")
    @Column(length = 255)
    private String linkedin;

    @Size(max = 255, message = "La página web no puede superar los 255 caracteres")
    @Column(name = "pagina_web", length = 255)
    private String paginaWeb;

    @OneToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "ponente_id", nullable = false, unique = true)
    @JsonIgnoreProperties({"perfilPonente", "hibernateLazyInitializer"})
    private Ponente ponente;
}
