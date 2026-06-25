package com.example.Trabajo.Practico.Integrador.Solavaggione.puerto;


import com.example.Trabajo.Practico.Integrador.Solavaggione.Enums.EstadoOperativo;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ExcepcionesGenerales.BadRequestException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.PuertoExceptions.PuertoNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.BuqueRepository;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos.PuertoRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.dtos.PuertoResponse;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.mapper.PuertoMapper;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class PuertoServiceImp implements PuertoService
{
    private final PuertoRepository puertoRepository;
    private final PuertoMapper puertoMapper;
    private final BuqueRepository buqueRepository;

    @Override
    @Transactional
    public PuertoResponse crearPuerto (PuertoRequest dto)
    {
        PuertoEntity puerto = puertoMapper.toEntity(dto);

        puerto.setEsActivo(true);

        PuertoEntity puertoGuardado = puertoRepository.save(puerto);

        return  puertoMapper.toDTO(puertoGuardado);
    }

    @Override
    @Transactional
    public PuertoResponse actualizarPuerto (Long id,  PuertoRequest dto)
    {
        PuertoEntity puerto = puertoRepository.findByIdPuertoAndEsActivoTrue(id)
                .orElseThrow(()->new PuertoNotFoundException("No se encontro el puerto con ese id o se encuentra inactivo"));

        puerto.setNombrePuerto(dto.getNombrePuerto());
        puerto.setPais(dto.getPais());

        PuertoEntity puertoGuardado = puertoRepository.save(puerto);
        return  puertoMapper.toDTO(puertoGuardado);
    }


    @Override
    @Transactional
    public void eliminarPuerto(Long id)
    {
        PuertoEntity puerto = puertoRepository.findByIdPuertoAndEsActivoTrue(id)
                .orElseThrow(()->new PuertoNotFoundException("No se encontro el puerto con ese id o se encuentra inactivo"));

        boolean tieneBuqueEnRuta = buqueRepository.existsByEsActivoTrueAndEstadoOperativoAndRutaComercial_IdPuerto(EstadoOperativo.EN_RUTA,id);
        if(tieneBuqueEnRuta)
        {
            throw new BadRequestException("No se puede dar de baja un puerto que tenga buques en ruta");
        }

        puerto.setEsActivo(false);
        puertoRepository.save(puerto);

    }

    @Override
    public PuertoResponse obtenerPuertoPorId(Long id)
    {
        PuertoEntity puerto = puertoRepository.findByIdPuertoAndEsActivoTrue(id)
                .orElseThrow(()->new PuertoNotFoundException("No se encontro el puerto con ese id o se encuentra inactivo"));

        return puertoMapper.toDTO(puerto);
    }

    @Override
    public List<PuertoResponse> listarTodosLosPuertos()
    {
        return puertoRepository.findAll().stream()
                .map(puertoMapper::toDTO)
                .toList();
    }

    @Override
    public List<PuertoResponse> listarTodosLosPuertosActivos()
    {
        return puertoRepository.findByEsActivoTrue().stream()
                .map(puertoMapper::toDTO)
                .toList();
    }






}
