package com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor;

import com.example.Trabajo.Practico.Integrador.Solavaggione.Enums.EstadoOperativo;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.BuqueExceptions.BuqueNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ClienteExceptions.ClienteNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ContenedoresExceptions.CapacidadExcedidaException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ContenedoresExceptions.CargaNoPermitidaException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ContenedoresExceptions.CodigoIdentificacionDuplicadoException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ContenedoresExceptions.ContenedorNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ExcepcionesGenerales.BadRequestException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.PuertoExceptions.PuertoNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.BuqueEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.buque.BuqueRepository;
import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.ClienteEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.cliente.ClienteRepository;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorEnbarqueDTO;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorRequest;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.dtos.ContenedorResponse;
import com.example.Trabajo.Practico.Integrador.Solavaggione.contenedor.mapper.ContenedorMapper;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.PuertoEntity;
import com.example.Trabajo.Practico.Integrador.Solavaggione.puerto.PuertoRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ContenedorServiceImp implements ContenedorService
{
    private final BuqueRepository buqueRepository;
    private final ClienteRepository clienteRepository;
    private final PuertoRepository puertoRepository;
    private final ContenedorRepository contenedorRepository;
    private final ContenedorMapper contenedorMapper;

    @Override
    @Transactional
    public ContenedorResponse crearContenedor (ContenedorRequest dto)
    {
        if (contenedorRepository.existsByCodigoIdentificacion(dto.getCodigoIdentificacion()))
        {
            throw new CodigoIdentificacionDuplicadoException("Ya existe un contenedor registrado con ese codigo de identificacion");
        }

        ClienteEntity cliente = clienteRepository.findByIdClienteAndEsActivoTrue(dto.getIdCliente())
                .orElseThrow(()->new ClienteNotFoundException("No se encontro el cliente por ese id o se encuentra inactivo"));

        PuertoEntity puerto = puertoRepository.findByIdPuertoAndEsActivoTrue(dto.getIdPuerto())
                .orElseThrow(()->new PuertoNotFoundException("No se encontro el puerto con ese id o se encuentra inactivo"));

        ContenedorEntity contenedor = contenedorMapper.toEntity(dto,cliente,puerto);
        contenedor.setCliente(cliente);
        contenedor.setPuerto(puerto);
        contenedor.setEsActivo(true);

        ContenedorEntity contenedorGuardado = contenedorRepository.save(contenedor);
        return contenedorMapper.toDTO(contenedorGuardado);
    }

    @Override
    @Transactional
    public ContenedorResponse embarcarContenedor(Long idContenedor, ContenedorEnbarqueDTO dto)
    {
        ContenedorEntity contenedor = contenedorRepository.findByIdContenedorAndEsActivoTrue(idContenedor)
                .orElseThrow(()->new ContenedorNotFoundException("No se encontro un contenedor con ese id o el contenedor se encuentra inactivo"));

        BuqueEntity buque = buqueRepository.findByIdBuqueAndEsActivoTrue(dto.getIdBuque())
                .orElseThrow(()->new BuqueNotFoundException("No se encontro un buque con ese id o el buque se encuentra inactivo"));

        // REGLA DE NEGOCIO PERSONALIZADA
        if (contenedor.isEsPeligroso() && !buque.isAdmiteCargaPeligrosa())
        {
            throw new CargaNoPermitidaException("No se puede embarcar: El contenedor contiene carga peligrosa y el buque no está autorizado para su transporte.");
        }

        // REGLA DE NEGOCIO 1 - VALIDACION DE ESTADO
        if (!EstadoOperativo.EN_PUERTO.equals(buque.getEstadoOperativo()))
        {
          throw new BadRequestException("No se puede enbarcar ya que el buque no se encuentra en el puerto");
        }

        // REGLA DE NEGOCIO 2 - VALIDACION DE RUTA COMERCIAL
        boolean puertoEnRuta = buque.getRutaComercial().contains(contenedor.getPuerto());
        if (!puertoEnRuta)
        {
            throw new BadRequestException("No se puede enbarcar ya que el buque no incluye el puerto de destino en su ruta de viaje");
        }

        //REGLA DE NEGOCIO 3 - CALCULO DE CAPACIDAD
        double pesoABordo = 0.0;

        if(buque.getContenedores()!=null)
        {
            pesoABordo = buque.getContenedores().stream()
                    .filter(ContenedorEntity::isEsActivo)
                    .mapToDouble(ContenedorEntity::getPesoToneladas)
                    .sum();
        }

        double pesoTotal = pesoABordo + contenedor.getPesoToneladas();

        // REGLA DE NEGOCIO 4 - LOGICA DE DESEMPLEO VIP

        if(pesoTotal > buque.getCapacidadMaximaToneladas())
        {
            // Caso A: Si el dueño del nuevo contenedor NO es VIP -> Falla inmediatamente
            if(!contenedor.getCliente().isEsVIP())
            {
                throw new CapacidadExcedidaException("El buque no cuenta con espacio suficiente en toneladas para este contenedor");
            }
            // Caso B: Si el dueño SÍ es VIP -> Buscamos desalojar a un contenedor regular (No VIP)
            double espacio = pesoTotal - buque.getCapacidadMaximaToneladas();

            ContenedorEntity contenedorADesalojar = buque.getContenedores().stream()
                    .filter(ContenedorEntity::isEsActivo)
                    .filter(c->!c.getCliente().isEsVIP())
                    .filter(c->c.getPesoToneladas() >= espacio)
                    .findFirst()
                    .orElseThrow(()->new BadRequestException("No existe ningún contenedor regular a bordo que libere el espacio suficiente para el cliente VIP."));

            // Aplicamos el "desembarque" del contenedor regular poniendo su buque en nulo

            contenedorADesalojar.setBuque(null);
            contenedorRepository.save(contenedorADesalojar);
        }

        // Si pasa los controles (o si se realizó el desalojo con éxito), asignamos el contenedor al buque

        contenedor.setBuque(buque);
        ContenedorEntity contenerdorGuardado = contenedorRepository.save(contenedor);
        return contenedorMapper.toDTO(contenerdorGuardado);
    }

    @Override
    @Transactional
    public ContenedorResponse actualizarContenedor (Long id, ContenedorRequest dto)
    {
        ContenedorEntity contenedor = contenedorRepository.findByIdContenedorAndEsActivoTrue(id)
                .orElseThrow(()->new ContenedorNotFoundException("No se encontro ningun contenedor con ese id o el contenedor se encuentra inactivo"));

        // ESCUDO EN LA ACTUALIZACIÓN: Si el código cambió, validamos que el nuevo no esté duplicado
        if (!contenedor.getCodigoIdentificacion().equals(dto.getCodigoIdentificacion()) && contenedorRepository.existsByCodigoIdentificacion(dto.getCodigoIdentificacion())) {
            throw new CodigoIdentificacionDuplicadoException("El código de identificacion pertenece a otro contenedor");
        }

        ClienteEntity cliente = clienteRepository.findByIdClienteAndEsActivoTrue(dto.getIdCliente())
                .orElseThrow(()->new ClienteNotFoundException("No se encontro ningun cliente con ese id o se encuentra inactivo"));

        PuertoEntity puerto = puertoRepository.findByIdPuertoAndEsActivoTrue(dto.getIdPuerto())
                .orElseThrow(()->new PuertoNotFoundException("No se encontro ningun puerto con ese id o el puerto se encuentra inactivo"));

        contenedor.setCodigoIdentificacion(dto.getCodigoIdentificacion());
        contenedor.setPesoToneladas(dto.getPesoToneladas());
        contenedor.setCliente(cliente);
        contenedor.setPuerto(puerto);

        ContenedorEntity contenerdorGuardado = contenedorRepository.save(contenedor);

        return contenedorMapper.toDTO(contenerdorGuardado);

    }


    @Override
    @Transactional
    public void eliminarContenedor(Long id)
    {
        ContenedorEntity contenedor = contenedorRepository.findByIdContenedorAndEsActivoTrue(id)
                .orElseThrow(() -> new ContenedorNotFoundException("Contenedor no encontrado o inactivo con ID: " + id));

        // REGLA DE NEGOCIO: Validar si está a bordo de un buque en viaje
        // Primero verificamos que el contenedor efectivamente tenga un buque asignado
        if (contenedor.getBuque() != null) {

            if (EstadoOperativo.EN_RUTA.equals(contenedor.getBuque().getEstadoOperativo()))
            {
                throw new BadRequestException("No se puede dar de baja el contenedor porque el buque asignado se encuentra actualmente EN_RUTA");
            }
        }

        contenedor.setEsActivo(false);
        contenedorRepository.save(contenedor);
    }

    @Override
    public ContenedorResponse obtenerContenedorPorId(Long id)
    {
        ContenedorEntity contenerdor = contenedorRepository.findByIdContenedorAndEsActivoTrue(id)
                .orElseThrow(()-> new ContenedorNotFoundException("No se encontro ningun contenedor con ese id o el contenedor se encuentra inactivo"));

        return contenedorMapper.toDTO(contenerdor);
    }

    @Override
    public List<ContenedorResponse> obtenerTodosLosContenedores()
    {
        return contenedorRepository.findAll().stream()
                .map(contenedorMapper::toDTO)
                .toList();
    }

    @Override
    public List<ContenedorResponse>obtenerTodosLosContenedoresActivos()
    {
        return contenedorRepository.findByEsActivoTrue().stream()
                .map(contenedorMapper::toDTO)
                .toList();
    }


}
