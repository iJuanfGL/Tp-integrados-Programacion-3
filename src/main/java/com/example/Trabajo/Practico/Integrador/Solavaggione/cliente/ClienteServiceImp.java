package com.example.Trabajo.Practico.Integrador.Solavaggione.cliente;

import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ExcepcionesGenerales.BadRequestException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ClienteExceptions.ClienteNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ClienteExceptions.DniDuplicadoException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.Mapper.ClienteMapper;
import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.dtos.ClienteRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.dtos.ClienteResponse;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.ContenedorEntity;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;



@Service
@RequiredArgsConstructor
public class ClienteServiceImp implements ClienteService
{
    private final ClienteRepository clienteRepository;
    private final ClienteMapper clienteMapper;

    @Override
    @Transactional
    public ClienteResponse crearCliente(ClienteRequest dto)
    {
        if (clienteRepository.existsByDni(dto.getDni()))
        {
            throw new DniDuplicadoException("Ya existe un cliente con ese DNI");
        }

        ClienteEntity cliente = clienteMapper.toEntity(dto);

        ClienteEntity clienteGuardado = clienteRepository.save(cliente);

        return clienteMapper.toDTO(clienteGuardado);
    }

    @Override
    @Transactional
    public ClienteResponse actualizarCliente (Long id,ClienteRequest dto)
    {
        ClienteEntity cliente = clienteRepository.findByIdClienteAndEsActivoTrue(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente no encontrado o inactivo con ID: " + id));

        if(!cliente.getDni().equals(dto.getDni()) && clienteRepository.existsByDni(dto.getDni()))
        {
            throw new DniDuplicadoException("Ya existe un cliente con ese DNI");
        }

        cliente.setRazonSocial(dto.getRazonSocial());
        cliente.setDni(dto.getDni());
        cliente.setEsVIP(dto.getEsVIP());

        ClienteEntity clienteActualizado = clienteRepository.save(cliente);

        return clienteMapper.toDTO(clienteActualizado);
    }


    @Override
    @Transactional
    public void eliminarCliente (Long id)
    {
        ClienteEntity cliente = clienteRepository.findById(id)
                .orElseThrow(()-> new ClienteNotFoundException("No se encontra una persona con ese id"));


        // Usamos la relación bidireccional .getContenedores() que mapeamos en la entidad

        boolean tieneContenedoresActivos = false;

        if (cliente.getContenedores()!=null)
        {
            tieneContenedoresActivos = cliente.getContenedores().stream()
                    .anyMatch(ContenedorEntity::isEsActivo);
        }
        if(tieneContenedoresActivos)
        {
            throw new BadRequestException("No se puede eliminar un cliente que tenga contenedores activos");
        }
        cliente.setEsActivo(false);
        clienteRepository.save(cliente);
    }




    @Override
    public ClienteResponse obtenerClientePorId(Long id)
    {
        ClienteEntity cliente = clienteRepository.findByIdClienteAndEsActivoTrue(id)
                .orElseThrow(() -> new ClienteNotFoundException("Cliente no fue encontrado o se encuentra inactivo"));

        return clienteMapper.toDTO(cliente);
    }

    @Override
    public List<ClienteResponse> listarTodosLosClientes()
    {
        return clienteRepository.findAll().stream()
                .map(clienteMapper::toDTO)
                .toList();
    }

    @Override
    public List<ClienteResponse> obtenerClientesActivos()
    {
        return clienteRepository.findByEsActivoTrue().stream()
                .map(clienteMapper::toDTO)
                .toList();
    }


}
