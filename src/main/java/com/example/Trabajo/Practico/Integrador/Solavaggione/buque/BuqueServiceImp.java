package com.example.Trabajo.Practico.Integrador.Solavaggione.buque;


import com.example.Trabajo.Practico.Integrador.Solavaggione.Enums.EstadoOperativo;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ExcepcionesGenerales.BadRequestException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.BuqueExceptions.BuqueNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.BuqueExceptions.MatriculaDuplicadaException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.PuertoExceptions.PuertoNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos.BuqueRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.dtos.BuqueResponse;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.mapper.BuqueMapper;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.ContenedorEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.PuertoEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.PuertoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@Service
@RequiredArgsConstructor
public class BuqueServiceImp implements BuqueService
{
    private final BuqueRepository buqueRepository;
    private final PuertoRepository puertoRepository;
    private final BuqueMapper buqueMapper;

    @Override
    @Transactional
    public BuqueResponse crearBuque(BuqueRequest dto)
    {
       if (buqueRepository.existsByMatriculaImo(dto.getMatriculaImo()))
       {
           throw new MatriculaDuplicadaException("Ya existe un buque con esa matricula");
       }

       BuqueEntity buque = buqueMapper.toEntity(dto);
       buque.setEsActivo(true);
       return buqueMapper.toDto(buqueRepository.save(buque));
    }

    @Override
    @Transactional
    public BuqueResponse actualizarBuque(Long id, BuqueRequest dto)
    {
        BuqueEntity buque = buqueRepository.findByIdBuqueAndEsActivoTrue(id)
                .orElseThrow(()->new BuqueNotFoundException("No se encontro un buque con ese id"));

        // ESCUDO PROTECTOR: Si la matrícula cambió, validamos que la nueva no esté duplicada
        if (!buque.getMatriculaImo().equals(dto.getMatriculaImo()) && buqueRepository.existsByMatriculaImo(dto.getMatriculaImo())) {
            throw new MatriculaDuplicadaException("La matrícula " + dto.getMatriculaImo() + " ya pertenece a otro buque.");
        }

        buque.setNombreBuque(dto.getNombreBuque());
        buque.setMatriculaImo(dto.getMatriculaImo());
        buque.setCapacidadMaximaToneladas(dto.getCapacidadMaximaToneladas());
        buque.setEstadoOperativo(dto.getEstadoOperativo());

        BuqueEntity buqueGuardado = buqueRepository.save(buque);

        return buqueMapper.toDto(buqueGuardado);
    }

    @Override
    @Transactional
    public void eliminarBuque(Long id)
    {
        BuqueEntity buque = buqueRepository.findByIdBuqueAndEsActivoTrue(id)
                .orElseThrow(()->new BuqueNotFoundException("No se encontro un buque con ese id"));


        if(EstadoOperativo.EN_RUTA.equals(buque.getEstadoOperativo()))
        {
            throw new BadRequestException("No se puede eliminar un buque que se encuentre EN_RUTA");
        }

        boolean tieneContenedoresActivos = false;

        if (buque.getContenedores()!=null)
        {
            tieneContenedoresActivos = buque.getContenedores().stream()
                    .anyMatch(ContenedorEntity::isEsActivo);
        }
        if(tieneContenedoresActivos)
        {
            throw new BadRequestException("No se puede eliminar este buque ya que tiene contenedores activos");
        }

        buque.setEsActivo(false);
        buqueRepository.save(buque);
    }

    @Override
    public BuqueResponse obtenerBuquePorId(Long id)
    {
        BuqueEntity buque = buqueRepository.findByIdBuqueAndEsActivoTrue(id)
                .orElseThrow(()->new BuqueNotFoundException("No se encontro un buque con ese id o se encuentra inactivo"));

        return buqueMapper.toDto(buque);
    }

    @Override
    public List<BuqueResponse> obtenerTodosLosBuques()
    {
        return buqueRepository.findAll().stream()
                .map(buqueMapper::toDto)
                .toList();
    }

    @Override
    public List<BuqueResponse> obtenerTodosLosBuquesActivos()
    {
        return buqueRepository.findByEsActivoTrue().stream()
                .map(buqueMapper::toDto)
                .toList();
    }

    @Override
    @Transactional
    public BuqueResponse agregarPuertoARuta(Long buqueId, Long puertoId)
    {
        // 1. Buscamos el Buque
        BuqueEntity buque = buqueRepository.findByIdBuqueAndEsActivoTrue(buqueId)
                .orElseThrow(() -> new BuqueNotFoundException("Buque no encontrado"));

        // 2. Buscamos el Puerto
        PuertoEntity puerto = puertoRepository.findByIdPuertoAndEsActivoTrue(puertoId)
                .orElseThrow(() -> new PuertoNotFoundException("Puerto no encontrado"));

        // 3. Validamos que el puerto no esté ya en la ruta para evitar duplicados
        if (buque.getRutaComercial().contains(puerto))
        {
            throw new BadRequestException("El puerto ya se encuentra en la ruta comercial de este buque");
        }

        // 4. Agregamos y guardamos (Hibernate hace el INSERT en la tabla intermedia automáticamente)
        buque.getRutaComercial().add(puerto);

        BuqueEntity buqueGuardado = buqueRepository.save(buque);
        return buqueMapper.toDto(buqueGuardado);
    }


}
