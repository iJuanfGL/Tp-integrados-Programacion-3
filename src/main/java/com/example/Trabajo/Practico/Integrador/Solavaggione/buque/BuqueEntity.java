package com.example.Trabajo.Practico.Integrador.Solavaggione.buque;


import com.example.Trabajo.Practico.Integrador.Solavaggione.Enums.EstadoOperativo;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.ContenedorEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.PuertoEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "buques")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BuqueEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idBuque;

    @Column(nullable = false)
    private String nombreBuque;

    @Column(nullable = false, unique = true)
    private String matriculaImo;

    @Column(nullable = false)
    private Double capacidadMaximaToneladas;

    @Column(nullable = false)
    @Enumerated(EnumType.STRING)
    private EstadoOperativo estadoOperativo;

    @Column(nullable = false)
    private boolean esActivo;

    @Column(nullable = false)
    private boolean admiteCargaPeligrosa;

    @ManyToMany
    @JoinTable(name = "buque_puerto",
        joinColumns = @JoinColumn(name = "buque_id", nullable = false),
            inverseJoinColumns = @JoinColumn(name = "puerto_id", nullable = false))
    private List<PuertoEntity> rutaComercial;

    @OneToMany(mappedBy = "buque", fetch = FetchType.LAZY)
    private List<ContenedorEntity> contenedores;



}
