package com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.mapper;




import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.PuertoEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos.PuertoRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos.PuertoResponse;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class PuertoMapper
{
    private final ModelMapper modelMapper;

    public PuertoEntity toEntity(PuertoRequest dto)
    {
        PuertoEntity puerto = modelMapper.map(dto, PuertoEntity.class);
        // Al ser un alta nueva, forzamos que el estado inicial sea activo
        puerto.setEsActivo(true);

        return puerto;
    }

    public PuertoResponse toDTO(PuertoEntity entity)
    {
        return modelMapper.map(entity, PuertoResponse.class);
    }
}
