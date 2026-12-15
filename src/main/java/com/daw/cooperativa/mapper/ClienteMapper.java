package com.daw.cooperativa.mapper;

import com.daw.cooperativa.dto.ClienteRequestDTO;
import com.daw.cooperativa.dto.ClienteResponseDTO;
import com.daw.cooperativa.dto.DireccionDTO;
import com.daw.cooperativa.model.Cliente;
import com.daw.cooperativa.model.Direccion;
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

        if (dto.direccion() != null) {
            Direccion direccion = toModel(dto.direccion());
            cliente.setDireccion(direccion);
        }

        return cliente;


    }

    public ClienteResponseDTO toDto(Cliente cliente){
        DireccionDTO dto = new DireccionDTO(cliente.getDireccion().getCiudad(),"calle","numero","piso","puerta",12,"españa");

        return new ClienteResponseDTO(cliente.getNombre(),cliente.getApellidos(), cliente.getNumTelefono(), cliente.getFechaNacimiento(),dto);
    }

    public Direccion toModel(DireccionDTO dto) {
        Direccion direccion = new Direccion();

        direccion.setCiudad(dto.ciudad());
        direccion.setCalle(dto.calle());
        direccion.setNumero(dto.numero());
        direccion.setPiso(dto.piso());
        direccion.setPuerta(dto.puerta());
        direccion.setCp(dto.cp());
        direccion.setPais(dto.pais());

        return direccion;
    }
}
