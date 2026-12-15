package com.daw.cooperativa.dto;

import java.util.Date;

public record ClienteResponseDTO(String nombre, String apellidos, String numTelefono, Date fechaNacimiento, DireccionDTO direccion){}


