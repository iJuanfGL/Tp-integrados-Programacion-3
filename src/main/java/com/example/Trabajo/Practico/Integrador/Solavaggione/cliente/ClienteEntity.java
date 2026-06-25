package com.example.Trabajo.Practico.Integrador.Solavaggione.cliente;


import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.ContenedorEntity;
import jakarta.persistence.*;
import lombok.*;

import java.util.List;


@Entity
@Table(name = "clientes")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ClienteEntity
{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idCliente;

    @Column(nullable = false)
    private String razonSocial;

    @Column(nullable = false, unique = true)
    private String dni;

    @Column(nullable = false)
    private boolean esVIP;

    @Column(nullable = false)
    private boolean esActivo;

    @OneToMany(mappedBy = "cliente", fetch = FetchType.LAZY)
    private List<ContenedorEntity> contenedores;


}
