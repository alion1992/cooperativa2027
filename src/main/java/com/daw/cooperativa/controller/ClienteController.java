package com.daw.cooperativa.controller;


import com.daw.cooperativa.dto.ClienteResponseDTO;
import com.daw.cooperativa.service.ClienteService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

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
}
