package com.example.Trabajo.Practico.Integrador.Solavaggione.buque.mapper;

import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.BuqueEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos.BuqueRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos.BuqueResponse;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class BuqueMapper
{
    private final ModelMapper modelMapper;

    public BuqueEntity toEntity(BuqueRequest dto)
    {
        BuqueEntity buque = modelMapper.map(dto, BuqueEntity.class);
        buque.setEsActivo(true);

        return buque;
    }

    public BuqueResponse toDto(BuqueEntity entity)
    {
        return modelMapper.map(entity, BuqueResponse.class);
    }
}
