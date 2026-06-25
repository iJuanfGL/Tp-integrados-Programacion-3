package com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.Mapper;

import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.ClienteEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.dtos.ClienteRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.dtos.ClienteResponse;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class ClienteMapper
{
    private final ModelMapper modelMapper;

    public ClienteEntity toEntity(ClienteRequest dto)
    {
        ClienteEntity cliente = modelMapper.map(dto, ClienteEntity.class);
        cliente.setEsActivo(true);

        return cliente;
    }

    public ClienteResponse toDTO(ClienteEntity entity)
    {
        return modelMapper.map(entity, ClienteResponse.class);
    }

}
