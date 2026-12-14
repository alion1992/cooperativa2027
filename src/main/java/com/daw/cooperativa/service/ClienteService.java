package com.daw.cooperativa.service;

import com.daw.cooperativa.dto.ClienteRequestDTO;
import com.daw.cooperativa.dto.ClienteResponseDTO;
import com.daw.cooperativa.mapper.ClienteMapper;
import com.daw.cooperativa.model.Cliente;
import com.daw.cooperativa.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;


@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteResponseDTO consultarCliente(Long id){
        ClienteMapper mapperCliente = new ClienteMapper();

        Cliente cliente = clienteRepository.findById(id).orElseThrow(() -> new ResponseStatusException(
                HttpStatus.NOT_FOUND,
                "No se ha encontrado el clinte"
        ));
        ClienteResponseDTO dto = mapperCliente.toDto(cliente);

        return dto;
    }

    public ClienteResponseDTO crearCliente(ClienteRequestDTO dto){
        ClienteMapper mapperCliente = new ClienteMapper();
        Cliente cliente = mapperCliente.toModel(dto);
        cliente = clienteRepository.save(cliente);
        return mapperCliente.toDto(cliente);

    }

    public List<ClienteResponseDTO> obtenerTodas() {
        List<Cliente> clientes = clienteRepository.findAll();
        List<ClienteResponseDTO> clientesResponse = new ArrayList<>();
        ClienteMapper mapperCliente = new ClienteMapper();
        for (int i = 0; i  < clientes.size(); i++){
            clientesResponse.add(mapperCliente.toDto(clientes.get(i)));
        }
        return clientesResponse;

    }



}
