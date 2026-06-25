package com.example.Trabajo.Practico.Integrador.Solavaggione.puerto;


import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.BuqueEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.ContenedorEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;

@Entity
@Table(name = "puertos")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PuertoEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPuerto;

    @Column(nullable = false)
    private String nombrePuerto;

    @Column(nullable = false)
    private String pais;

    @Column(nullable = false)
    private boolean esActivo;

    @ManyToMany(mappedBy = "rutaComercial")
    private List<BuqueEntity> buques;

    @OneToMany(mappedBy = "puerto", fetch = FetchType.LAZY)
    private List<ContenedorEntity> contenedores;



}
