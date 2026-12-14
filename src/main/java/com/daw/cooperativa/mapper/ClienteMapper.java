package com.daw.cooperativa.mapper;

import com.daw.cooperativa.dto.ClienteRequestDTO;
import com.daw.cooperativa.dto.ClienteResponseDTO;
import com.daw.cooperativa.model.Cliente;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
public class ClienteMapper {

    public Cliente toModel(ClienteRequestDTO dto){
        Cliente cliente = new Cliente();
        cliente.setNombre(dto.nombre());
        cliente.setApellidos(dto.apellidos());
        cliente.setFechaNacimiento(dto.fechaNacimiento());
        cliente.setNumTelefono(dto.numTelefono());

        return cliente;
    }

    public ClienteResponseDTO toDto(Cliente cliente){
        return new ClienteResponseDTO(cliente.getNombre(),cliente.getApellidos(), cliente.getNumTelefono(), cliente.getFechaNacimiento());
    }
}
