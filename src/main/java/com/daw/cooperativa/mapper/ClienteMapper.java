package com.daw.cooperativa.mapper;

import com.daw.cooperativa.dto.ClienteRequestDTO;
import com.daw.cooperativa.dto.ClienteResponseDTO;
import com.daw.cooperativa.dto.DireccionDTO;
import com.daw.cooperativa.model.Cliente;
import com.daw.cooperativa.model.Direccion;
import org.springframework.stereotype.Component;

@Component
public class ClienteMapper {

    public Cliente toModel(ClienteRequestDTO dto) {
        Cliente cliente = new Cliente();
        cliente.setNombre(dto.nombre());
        cliente.setApellidos(dto.apellidos());
        cliente.setFechaNacimiento(dto.fechaNacimiento());
        cliente.setNumTelefono(dto.numTelefono());

        if (dto.direccion() != null) {
            Direccion direccion = toModel(dto.direccion());
            cliente.setDireccion(direccion);
        }

        return cliente;


    }

    public ClienteResponseDTO toDto(Cliente cliente) {

        DireccionDTO direccionDTO = direccionToDto(cliente.getDireccion());

        return new ClienteResponseDTO(cliente.getNombre(), cliente.getApellidos(), cliente.getNumTelefono(), cliente.getFechaNacimiento(), direccionDTO);
    }

    public Direccion toModel(DireccionDTO dto) {
        Direccion direccion = new Direccion();

        direccion.setCiudad(dto.ciudad());
        direccion.setCalle(dto.calle());
        direccion.setNumero(dto.numero());
        direccion.setPiso(dto.piso());
        direccion.setPuerta(dto.puerta());
        direccion.setCp(dto.cp() != null ? dto.cp() : 0);
        direccion.setPais(dto.pais());

        return direccion;
    }

    private DireccionDTO direccionToDto(Direccion direccion) {

        if (direccion == null) {
            return null;
        }

        return new DireccionDTO(direccion.getCiudad(), direccion.getCalle(), direccion.getNumero(), direccion.getPiso(), direccion.getPuerta(), direccion.getCp(), direccion.getPais());
    }

}
