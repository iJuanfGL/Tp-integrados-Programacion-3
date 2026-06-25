package com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor;


import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.BuqueEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.ClienteEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.PuertoEntity;
import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "contenedores")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ContenedorEntity
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idContenedor;

    @Column(nullable = false, unique = true)
    private String codigoIdentificacion;

    @Column(nullable = false)
    private Double pesoToneladas;

    @Column(nullable = false)
    private boolean esActivo;

    @Column(nullable = false)
    private boolean esPeligroso;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cliente_id", nullable = false)
    private ClienteEntity cliente;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "puerto_id", nullable = false)
    private PuertoEntity puerto;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "buque_id", nullable = false)
    private BuqueEntity buque;



}
