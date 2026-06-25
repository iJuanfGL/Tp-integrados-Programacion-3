package com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones;


import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.BuqueExceptions.BuqueNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.BuqueExceptions.MatriculaDuplicadaException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ClienteExceptions.ClienteNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ClienteExceptions.DniDuplicadoException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ContenedoresExceptions.CapacidadExcedidaException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ContenedoresExceptions.CargaNoPermitidaException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ContenedoresExceptions.CodigoIdentificacionDuplicadoException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ContenedoresExceptions.ContenedorNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ExcepcionesGenerales.BadRequestException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.ExcepcionesGenerales.ResourceNotFoundException;
import com.example.Trabajo.Practico.Integrador.Solavaggione.Excepciones.PuertoExceptions.PuertoNotFoundException;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.FieldError;
import org.springframework.web.bind.MethodArgumentNotValidException;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class GlobalExceptionHandler
{
    @ExceptionHandler(MethodArgumentNotValidException.class) // Captura errores de validación de los DTOs
    public ResponseEntity<ErrorResponse> handleValidationExceptions(MethodArgumentNotValidException ex, HttpServletRequest request)
    {

        Map<String, String> errors = new HashMap<>(); // Crea el mapa para guardar el error

        ex.getBindingResult().getFieldErrors().forEach(error -> // Recorre la lista de campos que fallaron
                errors.put(error.getField(), error.getDefaultMessage())); // Guarda el nombre del campo y el mensaje

        ErrorResponse errorBody = ErrorResponse.builder() // Inicia la construcción de la respuesta personalizada
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .message("Se encontraron errores en los campos enviados.")
                .path(request.getRequestURI())
                .validaciones(errors) // Mete el mapa con el detalle de cada campo fallido
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(errorBody); // Envía la respuesta con el JSON y estado 400
    }

    @ExceptionHandler(ResourceNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleResourceNotFound(ResourceNotFoundException ex, HttpServletRequest request)
    {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())  // Fecha y hora en la cual ocurrio el error
                .status(HttpStatus.NOT_FOUND.value())  // Codigo de estado del error devuelto por el servidor
                .message(ex.getMessage())  //Mensaje personalizado dentro del service
                .path(request.getRequestURI())  //Endpoint en el cual ocurrio el error
                .build();   // Crea el objeto definitivo ErrorResponse
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(DniDuplicadoException.class)
    public ResponseEntity<ErrorResponse> handleDniDuplicado(DniDuplicadoException ex, HttpServletRequest request)
    {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(MatriculaDuplicadaException.class)
    public ResponseEntity<ErrorResponse> handleMatriculaDuplicada(MatriculaDuplicadaException ex, HttpServletRequest request)
    {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }


    @ExceptionHandler(BadRequestException.class)
    public ResponseEntity<ErrorResponse> handleBadRequest(BadRequestException ex, HttpServletRequest request)
    {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(ClienteNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleClienteNotFound(ClienteNotFoundException ex, HttpServletRequest request)
    {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(PuertoNotFoundException.class)
    public ResponseEntity<ErrorResponse> handlePuertoNotFound(PuertoNotFoundException ex, HttpServletRequest request)
    {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(BuqueNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleBuqueNotFound(BuqueNotFoundException ex, HttpServletRequest request)
    {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(ContenedorNotFoundException.class)
    public ResponseEntity<ErrorResponse> handleContenedorNotFound(ContenedorNotFoundException ex, HttpServletRequest request)
    {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.NOT_FOUND.value())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(error, HttpStatus.NOT_FOUND);
    }

    @ExceptionHandler(CapacidadExcedidaException.class)
    public ResponseEntity<ErrorResponse> handleCapacidadExcedida(CapacidadExcedidaException ex, HttpServletRequest request)
    {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CodigoIdentificacionDuplicadoException.class)
    public ResponseEntity<ErrorResponse> handleCodigoDuplicado(CodigoIdentificacionDuplicadoException ex, HttpServletRequest request)
    {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .build();
        return new ResponseEntity<>(error, HttpStatus.BAD_REQUEST);
    }

    @ExceptionHandler(CargaNoPermitidaException.class)
    public ResponseEntity<ErrorResponse> handleCargaNoPermitidaException(CargaNoPermitidaException ex, HttpServletRequest request) {
        ErrorResponse error = ErrorResponse.builder()
                .timestamp(LocalDateTime.now())
                .status(HttpStatus.BAD_REQUEST.value())
                .message(ex.getMessage())
                .path(request.getRequestURI())
                .validaciones(null) // No es un error de formato de campo, es de regla de negocio
                .build();

        return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(error);
    }

}
