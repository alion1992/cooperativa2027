package com.daw.cooperativa.controller;


import com.daw.cooperativa.dto.ClienteRequestDTO;
import com.daw.cooperativa.dto.ClienteResponseDTO;
import com.daw.cooperativa.mapper.ClienteMapper;
import com.daw.cooperativa.model.Cliente;
import com.daw.cooperativa.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping("/{id}")
    public ResponseEntity<ClienteResponseDTO> consultarCliente(@PathVariable Long id){
        ClienteResponseDTO dto = clienteService.consultarCliente(id);
        return ResponseEntity.ok(dto);
    }

    @PostMapping
    public ResponseEntity<ClienteResponseDTO> crearCliente(@RequestBody ClienteRequestDTO body){
        ClienteResponseDTO dto = clienteService.crearCliente(body);
        return ResponseEntity.ok(dto);
    }

    @GetMapping
    public ResponseEntity<List<ClienteResponseDTO>> obtenerTodas() {
        ClienteMapper mapperCliente = new ClienteMapper();
        List<ClienteResponseDTO> respuesta = clienteService.obtenerTodas();


        return ResponseEntity.ok(respuesta);
    }


}
