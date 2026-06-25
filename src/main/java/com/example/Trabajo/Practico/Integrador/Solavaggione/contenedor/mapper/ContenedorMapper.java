package com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.mapper;


import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.ClienteEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.ContenedorEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorResponse;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.PuertoEntity;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;


@Component
@RequiredArgsConstructor // Usamos la inyección moderna por constructor de Lombok
public class ContenedorMapper {

    private final ModelMapper modelMapper;

    /**
     * Convierte de Entidad JPA a DTO de salida (Response).
     * Aplica lógica segura por si el buque es nulo (contenedor en tierra).
     */
    public ContenedorResponse toDTO(ContenedorEntity entity)
    {
        // Mapeo automático de campos básicos y relaciones por coincidencia de nombres
        ContenedorResponse dto = modelMapper.map(entity, ContenedorResponse.class);

        // ModelMapper strict suele resolver bien las uniones si se llaman similar,
        // pero aseguramos manualmente las relaciones para evitar sorpresas o NullPointerException:
        if (entity.getCliente() != null)
        {
            dto.setIdCliente(entity.getCliente().getIdCliente());
            dto.setClienteRazonSocial(entity.getCliente().getRazonSocial());
            dto.setClienteEsVIP(entity.getCliente().isEsVIP());
        }

        if (entity.getPuerto() != null)
        {
            dto.setIdPuertoDestino(entity.getPuerto().getIdPuerto());
            dto.setPuertoNombre(entity.getPuerto().getNombrePuerto());
        }

        // ¡MUY IMPORTANTE! Validación requerida por la lógica de negocio:
        // Si el contenedor está en tierra, el buque es nulo en la BD.
        if (entity.getBuque() != null)
        {
            dto.setIdBuque(entity.getBuque().getIdBuque());
            dto.setBuqueNombre(entity.getBuque().getNombreBuque());
        } else
        {
            dto.setIdBuque(null);
            dto.setBuqueNombre("EN TIERRA (Esperando Embarque)");
        }

        return dto;
    }

    /**
     * Convierte de ContenedorRequest a la Entidad JPA.
     * Nota: No le asigna Buque acá, ya que se crea inicialmente en tierra.
     */
    public ContenedorEntity toEntity(ContenedorRequest dto, ClienteEntity cliente, PuertoEntity puerto)
    {
        return ContenedorEntity.builder()
                .codigoIdentificacion(dto.getCodigoIdentificacion())
                .pesoToneladas(dto.getPesoToneladas())
                .cliente(cliente)
                .puerto(puerto)
                .buque(null) // Todo contenedor nuevo arranca inicialmente en tierra
                .esActivo(true)
                .build();
    }
}